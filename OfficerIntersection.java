public class OfficerIntersection extends Intersection {
     private TrafficOfficer trafficOfficer;

    public Vehicle selectNextVehicle(int second) {
        return null;
    }

    public boolean canCross(
        Vehicle vehicle, Road incomingRoad, int second
    ) {
        return false;
    }

    public TrafficOfficer getTrafficOfficer() {
        return null;
    }
}
