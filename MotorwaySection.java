public class MotorwaySection extends Road {
     private double minimumSpeedKmh;

    public MotorwaySection(String code, Intersection start, Intersection end, double lengthMeters, double speedLimitKmh, double minimumSpeedKmh) {
        super(code, start, end, lengthMeters, speedLimitKmh);
        this.minimumSpeedKmh = minimumSpeedKmh;
    }
    
    public boolean isAllowed(Vehicle vehicle) {
        
        if (vehicle instanceof EmergencyVehicle) {
            return true; 
        }
        
        return vehicle.getMaxSpeedKmh() >= minimumSpeedKmh && getLegalSpeed(vehicle) >= minimumSpeedKmh;
    }
    
    public String toString() {
        return "motorway section (minimum " + minimumSpeedKmh + " km/h)";
    }
}
