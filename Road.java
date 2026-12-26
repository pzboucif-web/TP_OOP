public abstract class Road {
    private String code;
    private Intersection start;
    private Intersection end;
    private double lengthMeters;
    private double speedLimitKmh;
    
    public double getLengthMeters() {
        return lengthMeters;
    }
    
    public Intersection getStart(){
        return this.start;
    }
    
    public Intersection getEnd(){
        return this.end;
    }
    
    public double getSpeedLimitKmh(){
     return speedLimitKmh;   
    }
    
    public boolean isValidPosition(double positionMeters) {
        return false;
    }

    public double getLegalSpeed(Vehicle vehicle) {
        return 0.0;
    }

    public abstract boolean isAllowed(Vehicle vehicle);

    public String getCode() {
        return null;
    }
}
