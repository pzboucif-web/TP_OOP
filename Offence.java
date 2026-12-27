public class Offence {
    private int second;
    private Vehicle vehicle;
    private Road road;
    private OffenceType type;
    private EnforcementUnit detectionSource;
    private double measuredSpeedKmh;

    public Offence(int second, Vehicle vehicle, Road road, OffenceType type, EnforcementUnit detectionSource, Double measuredSpeedKmh) {
    this.second = second;
    this.vehicle = vehicle;
    this.road = road;
    this.type = type;
    this.detectionSource = detectionSource;
    this.measuredSpeedKmh = measuredSpeedKmh;
}

    public boolean sameIdentity(Offence other) {
        return false;
    }

    public String toRegisterLine() {
        return null;
    }
}