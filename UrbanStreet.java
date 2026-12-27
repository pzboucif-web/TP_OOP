public class UrbanStreet extends Road {
    
    private boolean closedToHeavyVehicles;

    public UrbanStreet(String code, Intersection start, Intersection end, double lengthMeters, double speedLimitKmh) {
        super(code, start, end, lengthMeters, speedLimitKmh);
        this.closedToHeavyVehicles = closedToHeavyVehicles;
    }
    
     public void closeToHeavyVehicles() {
        closedToHeavyVehicles = true;
    }
    
    public boolean isAllowed(Vehicle vehicle) {
        return !(closedToHeavyVehicles && vehicle instanceof HeavyVehicle);
    }
    
    public String toString() {
        return "urban street" + (closedToHeavyVehicles ? " (closed to heavy vehicles)" : "");
    }
}
