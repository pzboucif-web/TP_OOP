
public abstract class Road {
    private String code;
    private Intersection start;
    private Intersection end;
    private double lengthMeters;
    private double speedLimitKmh;
    

    protected Road(String code, Intersection start, Intersection end, double lengthMeters, double speedLimitKmh) {
        this.code = code;
        this.start = start;
        this.end = end;
        this.lengthMeters = lengthMeters;
        this.speedLimitKmh = speedLimitKmh;
    }
    
    public String getCode() {
        return code;
    }

    public double getLengthMeters() {
        return lengthMeters;
    }

    public double getSpeedLimitKmh() {
        return speedLimitKmh;
}

    public Intersection getStart(){
        return start;
}
    
    public Intersection getEnd(){
        return end;
}

    public boolean isValidPosition(double positionMeters) {
        return positionMeters >= 0 && positionMeters <= lengthMeters;
}

    public double getLegalSpeed(Vehicle vehicle) {
        double speedLimit = getSpeedLimitKmh();

    if (vehicle instanceof HeavyVehicle) {
        return 0.80 * speedLimit;
    }

    if (vehicle instanceof EmergencyVehicle) {
        return 1.30 * speedLimit;
    }

    return speedLimit;
    
}

    public abstract boolean isAllowed(Vehicle vehicle);

}
