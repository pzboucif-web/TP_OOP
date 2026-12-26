public class PriorityIntersection extends Intersection {
     private Road mainRoad;

<<<<<<< HEAD
    public PriorityIntersection(String code, String name) {
        super(code, name);
    }
=======
    public PriorityIntersection(String code,  String name) {
        super(code,name);
        this.mainRoad = null;
}
>>>>>>> 3c25ec67757f294f5f62e421a88db0ca6689f0e7
    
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
        return mainRoad == null || incomingRoad == mainRoad || getNextVehicle(mainRoad) == null;
    }
    
    public String toString() {
        return "priority" + (mainRoad == null ? "" : " (main road " + mainRoad.getCode() + ")");
    }
}
