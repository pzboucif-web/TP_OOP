public class PriorityIntersection extends Intersection {
     private Road mainRoad;

    public PriorityIntersection(String code,  String name) {
        super(code,name);
        this.mainRoad = null;
}
    
    public void setMainRoad(Road road) {
        if (!getIncomingRoads().contains(road)) {
            throw new IllegalArgumentException("The main road must arrive at " + getCode());
        }
        this.mainRoad = road;
    }

    public Road getMainRoad() {
        return mainRoad;
    }
    
    public Vehicle selectNextVehicle(int second) {
        return findNextAllowed(second);
    }

    public boolean canCross( Vehicle vehicle, Road incomingRoad, int second) {
        
        if (vehicle == null || vehicle != getNextVehicle(incomingRoad)) {
            return false;    // only the head of a queue may cross
        }
        
        if (vehicle instanceof EmergencyVehicle) {
            return true;
        }
        
        return mainRoad == null || incomingRoad == mainRoad || getNextVehicle(mainRoad) == null;
    }
    
    public String toString() {
        return "priority" + (mainRoad == null ? "" : " (main road " + mainRoad.getCode() + ")");
    }
}
