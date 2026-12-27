import java.util.List;
import java.util.ArrayList;

public class TrafficLight {
    private List<Road> controlledRoads;
    private LightColor color;
    
    public TrafficLight(LightColor color) {
        controlledRoads = new ArrayList<>();
        this.color = color;
    }
    
     public void setColor(LightColor color) {
        this.color = color;
    }

    public LightColor getColor() {
        return color;
    }

    public void addControlledRoad(Road road) {
    if (road != null && !controlledRoads.contains(road)) {
        controlledRoads.add(road);
    }
}

    public boolean controls(Road road) {
        return controlledRoads.contains(road);
    }
    
     public String toString() {
        StringBuilder text = new StringBuilder(color.toString()).append(" for roads:");
        
        for (Road road : controlledRoads) {
            text.append(' ').append(road.getCode());
        }
        
        return text.toString();
    }
}
