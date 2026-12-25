import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.HashMap;
import java.util.LinkedList;
public abstract class Intersection {
     private String code;
    private List<Road> incomingRoads;
    private List<Road> outgoingRoads;
    private Map<Road, Queue<Vehicle>> waitingQueues;

    public Intersection() {
        incomingRoads = new ArrayList<Road>();
        outgoingRoads = new ArrayList<Road>();
        waitingQueues = new HashMap<Road, Queue<Vehicle>>();
    }

    public void addIncomingRoad(Road road) {
    }

    public void addOutgoingRoad(Road road) {
    }

    public void addVehicleToQueue(Vehicle vehicle, Road road, int second) {
    }

    public Vehicle getNextVehicle(Road road) {
        return null;
    }

    public Vehicle removeNextVehicle(Road road) {
        return null;
    }

    public abstract Vehicle selectNextVehicle(int second);

    public void cross(Vehicle vehicle, int second) {
    }

    public abstract boolean canCross(Vehicle vehicle, Road incomingRoad, int second);
    
}
