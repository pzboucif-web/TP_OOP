public class Offence {
    private int second;
    private Vehicle vehicle;
    private Road road;
    private OffenceType type;
    private EnforcementUnit detectionSource;
    private Double measuredSpeedKmh;

    public Offence(int second, Vehicle vehicle, Road road, OffenceType type, EnforcementUnit detectionSource, Double measuredSpeedKmh) {
    this.second = second;
    this.vehicle = vehicle;
    this.road = road;
    this.type = type;
    this.detectionSource = detectionSource;
    this.measuredSpeedKmh = measuredSpeedKmh;
}

    public int getSecond() {
    return second;
    }

    public Road getRoad() {
    return road;
    }

    public Double getMeasuredSpeedKmh() {
    return measuredSpeedKmh;
    }

    public OffenceType getType(){
        return this.type;
    }
    
    public Vehicle getVehicle(){
        return this.vehicle;
    }
    
    public boolean sameIdentity(Offence other) {
        return other!=null && this.vehicle==other.vehicle && this.road==other.road && this.type==other.type;
    }

    public String toRegisterLine() {
        String s= second+" | "+vehicle.getRegistration()+" | "+road.getCode()+" | "+type;
        
        if(detectionSource instanceof Radar){
            Radar  radar=(Radar) detectionSource;
            s+= " | Radar "+ radar.getRoad().getCode()+" at " +radar.getPositionMeters()+" m";
        }
        else if (detectionSource instanceof EnforcementOfficer){
            EnforcementOfficer officer = (EnforcementOfficer) detectionSource;
            s+=" | Officer "+officer.getName()+" ("+road.getCode()+" at "+officer.getPositionMeters()+" m)";
        }
         else if (detectionSource instanceof RedLightCamera) {
            s += " | Camera at the end of " + road.getCode();
    }
    
            if(type == OffenceType.SPEEDING) {
        s += " | " + measuredSpeedKmh + " km/h";
    }
    
    return s;
}

public String toShortLine() {
    return vehicle.getRegistration() + " | "
        + road.getCode() + " | " + type;
}
}