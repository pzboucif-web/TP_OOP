import java.util.List;

public class EnforcementOfficer extends PoliceOfficer implements EnforcementUnit {

    private Road road;
    private double positionMeters;
    public EnforcementOfficer (String name, String badgeNumber,Road road, double positionMeters){
        super(name ,badgeNumber);
        this.positionMeters = positionMeters;
        this.road = road;
    }

    public Road getRoad() {
        return road;
    }

    public double getPositionMeters() {
        return positionMeters;
    }

    public List<Offence> detect(Vehicle vehicle, int second) {
        return null;
    }
}