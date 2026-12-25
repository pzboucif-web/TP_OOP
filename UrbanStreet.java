public class UrbanStreet extends Road {
    
    private boolean closedToHeavyVehicles;

    public boolean isAllowed(Vehicle vehicle) {
        return false;
    }
}
