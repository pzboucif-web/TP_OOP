public class Offence {
    private int second;
    private Vehicle vehicle;
    private Road road;
    private OffenceType type;
    private EnforcementUnit detectionSource;
    private double measuredSpeedKmh;

    public boolean sameIdentity(Offence other) {
        return false;
    }

    public String toRegisterLine() {
        return null;
    }
}