import java.util.List;
import java.util.ArrayList;
public class TrafficLight {
    private List<Road> controlledRoads;
    private LightColor color;
    public TrafficLight() {
        controlledRoads = new ArrayList<Road>();
        color = LightColor.RED;
    }

    public void setColor(LightColor color) {
    }

    public LightColor getColor() {
        return null;
    }

    public boolean controls(Road road) {
        return false;
    }
}
