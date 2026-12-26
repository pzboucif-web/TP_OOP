import java.util.List;

public class EnforcementOfficer extends PoliceOfficer implements EnforcementUnit {

    private Road road;
    private double positionMeters;

    public Road getRoad() {
        return null;
    }

    public double getPositionMeters() {
        return 0;
    }

    public List<Offence> detect(Vehicle vehicle, int second) {
        return null;
    }
}