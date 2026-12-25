public class TrafficOfficer extends PoliceOfficer {

 public Vehicle authorizeNextVehicle(
        OfficerIntersection intersection, int second
    ) {
        return null;
    }

    public boolean isAuthorized(Vehicle vehicle) {
        return false;
    }
}
