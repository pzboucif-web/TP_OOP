import java.util.List;
public interface EnforcementUnit {
    Road getRoad();

    double getPositionMeters();

    List<Offence> detect(Vehicle vehicle, int second);
}
