
public abstract class Road {
    private String code;
    private Intersection start;
    private Intersection end;
    private double lengthMeters;
    private double speedLimitKmh;
    
<<<<<<< HEAD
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

    public Intersection getStart() {
        return start;
    }

    public Intersection getEnd() {
        return end;
    }

    public double getLengthMeters() {
        return lengthMeters;
    }

    public double getSpeedLimitKmh() {
        return speedLimitKmh;
    }

=======
    public double getLengthMeters() {
        return lengthMeters;
    }
    
    public Intersection getStart(){
        return this.start;
    }
    
    public Intersection getEnd(){
        return this.end;
    }
    
>>>>>>> 4eed2fe4e386a297c65f7aa5661ac6b02cae1b45
    public boolean isValidPosition(double positionMeters) {
        return positionMeters >= 0 && positionMeters <= lengthMeters;
    }

    public double getLegalSpeed(Vehicle vehicle) {
        return 0.0;
    }

    public abstract boolean isAllowed(Vehicle vehicle);

}
