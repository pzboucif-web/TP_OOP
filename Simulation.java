import java.util.List;
import java.util.ArrayList;

public class Simulation {
    private District district;
    private Scenario scenario;
    private Placement placement;
    private OffenceRegister register;
    private List<Offence> committedOffences;
    private int currentSecond;
    
    public Simulation(District district, Scenario scenario, Placement placement) {
        this.district = district;
        this.scenario = scenario;
        this.placement = placement;
        register = new OffenceRegister();
        committedOffences = new ArrayList<Offence>();
        currentSecond = 1;
    }

    public void checkRoadOffences(Vehicle vehicle, Road road) {
     if (vehicle instanceof EmergencyVehicle) {
        return;
    }
    
    if (vehicle.getEffectiveSpeedKmh() > vehicle.getLegalSpeed(road)) {

        Offence speeding = new Offence(currentSecond,vehicle,road,OffenceType.SPEEDING,null,vehicle.getEffectiveSpeedKmh());

        recordCommittedOffence(speeding);
    }

    if (!road.isAllowed(vehicle)) {

        Offence prohibited = new Offence(currentSecond,vehicle,road, OffenceType.PROHIBITED_ROAD,null,null);

        recordCommittedOffence(prohibited);
    }
}

public void checkRedLightOffence(Vehicle vehicle, Intersection intersection) {

    if (!(intersection instanceof TrafficLightIntersection)) {
        return;
    }

    if (vehicle instanceof EmergencyVehicle || !vehicle.runsRedLights()) {
        return;
    }

    TrafficLightIntersection lights =(TrafficLightIntersection) intersection;

    TrafficLight light = lights.getLight(vehicle.getCurrentRoad());

    if (light != null && light.getColor() == LightColor.RED) {

        Offence offence = new Offence(currentSecond,vehicle,vehicle.getCurrentRoad(),OffenceType.RED_LIGHT,null,null);

        recordCommittedOffence(offence);
    }
}

    public boolean allVehiclesFinished() {

    for (Vehicle vehicle : scenario.getVehicles()) {
        if (!vehicle.hasFinishedItinerary()) {
            return false;
        }
    }

    return true;
}

    public void run() {

    try {
        district.validateNetwork();
        scenario.validate(district);
        placement.validate(district);

        for (Vehicle vehicle : scenario.getVehicles()) {
            vehicle.enterRoad(vehicle.getNextRoad());
            checkRoadOffences(vehicle, vehicle.getCurrentRoad());
        }

        while (!allVehiclesFinished()) {
            runOneSecond();
        }
        
        printResults();

    } catch (InvalidPlacementException |
             InvalidItineraryException |
             InvalidSpeedException e) {

        System.out.println("Simulation error: " + e.getMessage());
    }
}

    public void runOneSecond() throws InvalidItineraryException {
            //  Update traffic lights
    for (Intersection intersection : district.getIntersections()) {
        if (intersection instanceof TrafficLightIntersection) {
            TrafficLightIntersection lights = (TrafficLightIntersection) intersection;
            lights.updateLights(currentSecond);
        }
    }
    //  Move vehicles
    for (Vehicle vehicle : scenario.getVehicles()) {
        if (!vehicle.hasFinishedItinerary()) {
            vehicle.moveOneSecond(currentSecond);
        }
    }
    //  Detect offences
    for (Vehicle vehicle : scenario.getVehicles()) {

        if (vehicle.hasFinishedItinerary()) {
            continue;
        }

        Road road = vehicle.getCurrentRoad();

        if (road != null) {
            List<EnforcementUnit> units = placement.getUnitsOnRoad(road);

            for (EnforcementUnit unit : units) {

                List<Offence> detected = unit.detect(vehicle, currentSecond);

                for (Offence offence : detected) {
                    register.addOffence(offence);
                }
            }
        }
    }
    //  Process intersections
    for (Intersection intersection : district.getIntersections()) {

        Vehicle vehicle = intersection.selectNextVehicle(currentSecond);

        while (vehicle != null) {

            checkRedLightOffence(vehicle, intersection);

            intersection.cross(vehicle, currentSecond);

            // Check offences on the new road
            if (!vehicle.hasFinishedItinerary()) {
                checkRoadOffences(vehicle, vehicle.getCurrentRoad());
            }

            vehicle = intersection.selectNextVehicle(currentSecond);
        }
    }
    currentSecond++;
}

    public void recordCommittedOffence(Offence offence) {
        if(offence!=null){
            for(Offence existing: committedOffences){
                if(existing.sameIdentity(offence))return;
            }
            committedOffences.add(offence);
        }
    }

    public List<Offence> getCommittedOffences() {
    return new ArrayList<Offence>(committedOffences);
}

    public List<Offence> getReportedOffences() {
        return register.getAllOffences();
    }
    
    public List<Offence> getUnreportedOffences() {
        List<Offence> result= new ArrayList<Offence>();
        List<Offence> committed= this.getCommittedOffences();
        List<Offence> reported= this.getReportedOffences();
        
        for(Offence offence : committed){
            if(!(offence.getVehicle() instanceof EmergencyVehicle)){
                boolean found = false;
                for (Offence r : reported) {
                if (r.sameIdentity(offence)) {
                found = true;
                break;
                }
              }
        
                if(!found) result.add(offence);
            }
        }
        return result;
    }

    public double calculateDetectionRate() {
        double nbReported=getReportedOffences().size() ;
        double nbCommitted = getCommittedOffences().size();
        if(nbCommitted!=0){
            return nbReported/nbCommitted;
        }
        else
        return 0;
    }

    public void printResults() {
        
    System.out.println("=== REGISTER ===");
    for (Offence offence : getReportedOffences()) {
        System.out.println(offence.toRegisterLine());
    }

    System.out.println("=== OFFENCES PER TYPE ===");
    System.out.println("SPEEDING: "+ register.countByType(OffenceType.SPEEDING)+" | "+"RED_LIGHT: "+ register.countByType(OffenceType.RED_LIGHT)+" | "+ "PROHIBITED_ROAD: "+ register.countByType(OffenceType.PROHIBITED_ROAD));

    System.out.println("=== COMMITTED OFFENCES NOT REPORTED ===");
    List<Offence> unreported = getUnreportedOffences();

    for (Vehicle vehicle : scenario.getVehicles()) {
        for (Offence offence : unreported) {
            if (offence.getVehicle() == vehicle) {
                System.out.println(offence.toShortLine());
            }
        }
    }

    System.out.println("=== DETECTION RATE ===");
    int reported = getReportedOffences().size();
    int committed = getCommittedOffences().size();

    System.out.printf("%d/%d = %.2f%n",reported, committed, calculateDetectionRate());
}
}