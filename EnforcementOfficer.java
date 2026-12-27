import java.util.List;
import java.util.ArrayList;

public class EnforcementOfficer extends PoliceOfficer implements EnforcementUnit {

    private Road road;
    private double positionMeters;
    public EnforcementOfficer (String name, String badgeNumber,Road road, double positionMeters){
        super(name ,badgeNumber);
        this.positionMeters = positionMeters;
        this.road = road;
    }

    @Override 
    public Road getRoad() {
        return road;
    }

    @Override
    public double getPositionMeters() {
        return positionMeters;
    }

    @Override
    public List<Offence> detect(Vehicle vehicle, int second) {
        
        List<Offence> offences = new ArrayList<Offence>();
        if (vehicle instanceof EmergencyVehicle) {
            return offences;
        }
        
        if (vehicle.getCurrentRoad() != road) {
            return offences;
        }
        
        double currentPosition = vehicle.getPositionMeters();
        double distancePerSecond = vehicle.getEffectiveSpeedKmh() * 1000 / 3600;
        double previousPosition = currentPosition - distancePerSecond;

        if (previousPosition < positionMeters && currentPosition >= positionMeters) {
            
            if(!road.isAllowed(vehicle)){
            Offence offence = new Offence(second, vehicle, road, OffenceType.PROHIBITED_ROAD, this, null);
            offences.add(offence);
         }
        double measuredSpeed = vehicle.getUsualSpeedKmh();
        double legalSpeed = vehicle.getLegalSpeed(road);
        
         if (measuredSpeed>legalSpeed){
            Offence offence = new Offence(second, vehicle, road, OffenceType.SPEEDING, this, measuredSpeed);
            offences.add(offence);
         }
        
    }
    return offences;
    }
}