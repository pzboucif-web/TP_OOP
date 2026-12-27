public class OfficerIntersection extends Intersection {
     private TrafficOfficer trafficOfficer;

    public OfficerIntersection(String code, String name, TrafficOfficer trafficOfficer) {
        super(code, name);
        this.trafficOfficer = trafficOfficer;
    }
    
    public TrafficOfficer getTrafficOfficer() {
        return trafficOfficer;
    }
    
    public Vehicle selectNextVehicle(int second) {
        
        trafficOfficer.authorizeNextVehicle(this, second);
        return findNextAllowed(second);
        
    }

    public boolean canCross(Vehicle vehicle, Road incomingRoad, int second) {
        
        if (vehicle == null || vehicle != getNextVehicle(incomingRoad)) {
            return false;
        }
        
        return vehicle instanceof EmergencyVehicle || trafficOfficer.isAuthorized(vehicle);
    }
    
    public String toString() {
        return "traffic officer " + trafficOfficer.getName() + " (badge " + trafficOfficer.getBadgeNumber() + ")";
    }
}
