import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.ArrayDeque;


public abstract class Intersection {
    private String code;
    private String name;
    private List<Road> incomingRoads;
    private List<Road> outgoingRoads;
    private Map<Road, Queue<Vehicle>> waitingQueues;
    
    private int examinedSecond = -1;
    private int nextRoadIndex = 0;

    public Intersection(String code, String name) {
        this.code = code;
        this.name = name;
        incomingRoads = new ArrayList<>();
        outgoingRoads = new ArrayList<>();
        waitingQueues = new HashMap<>();
    }
    
    public List<Road> getIncomingRoads() {
        return new ArrayList<Road>(incomingRoads);
    }

    public List<Road> getOutgoingRoads() {
        return new ArrayList<Road>(outgoingRoads);
    }

    public String getCode() {
        return code;
    }
    
    public String getName() {
        return name;
    }

    public void addIncomingRoad(Road road) {
        incomingRoads.add(road);
        waitingQueues.put(road, new ArrayDeque<>());
    }

    public void addOutgoingRoad(Road road) {
        outgoingRoads.add(road);
    }

    public void addVehicleToQueue(Vehicle vehicle, Road road, int second) {
        Queue<Vehicle> queue = waitingQueues.get(road);
        
        if (!(vehicle instanceof EmergencyVehicle)) {
            queue.add(vehicle);
            return;
        }
        
        Queue<Vehicle> reordered = new ArrayDeque<Vehicle>();
        
        for (Vehicle waiting : queue) {          // 1) emergencies already there
            if (waiting instanceof EmergencyVehicle) {
                reordered.add(waiting);
            }
        }
        
        reordered.add(vehicle);                  // 2) the new emergency vehicle
        
        for (Vehicle waiting : queue) {          // 3) everybody else, same order
            if (!(waiting instanceof EmergencyVehicle)) {
                reordered.add(waiting);
            }
        }
        
        waitingQueues.put(road, reordered);
    }

    public Vehicle getNextVehicle(Road road) {
        Queue<Vehicle> queue = waitingQueues.get(road);
        return queue == null ? null : queue.peek();
    }

    public Vehicle removeNextVehicle(Road road) {
        Queue<Vehicle> queue = waitingQueues.get(road);
        return queue == null ? null : queue.poll();
    }

    public abstract Vehicle selectNextVehicle(int second);

    public void cross(Vehicle vehicle, int second) throws InvalidItineraryException {
        Road from = vehicle.getCurrentRoad();    
        
        if (getNextVehicle(from) != vehicle) {
            throw new IllegalStateException(vehicle.getRegistration() + " is not at the head of its queue");
        }
        
        removeNextVehicle(from); 
        Road nextRoad = vehicle.getNextRoad();

        if (nextRoad == null) {
        vehicle.finishItinerary();
        } else {
        vehicle.enterRoad(nextRoad);
        }
    }

    public abstract boolean canCross(Vehicle vehicle, Road incomingRoad, int second);
    
    protected Vehicle findNextAllowed(int second) {
        
        if (second != examinedSecond) {   // first call of a new second
            examinedSecond = second;
            nextRoadIndex = 0;
        }
        
        while (nextRoadIndex < incomingRoads.size()) {
            Road road = incomingRoads.get(nextRoadIndex);
            nextRoadIndex++;
            Vehicle head = getNextVehicle(road);
            
            if (head != null && head.getQueueArrivalSecond() < second && (head instanceof EmergencyVehicle || canCross(head, road, second))) {
                return head;
            }
        }
        
        return null;
    }
}
