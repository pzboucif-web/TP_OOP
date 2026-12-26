import java.util.List;
import java.util.ArrayList;

public class District {
     private String name;
    private List<Road> roads;
    private List<Intersection> intersections;

    public District() {
        roads = new ArrayList<Road>();
        intersections = new ArrayList<Intersection>();
    }
    
    public List<Road> getListRoads(){
        return roads;
    }
    
    public List<Intersection> getListIntersections(){
        return intersections;
    }
    
    public void addIntersection(Intersection intersection) {
    }

    public void addRoad(Road road) {
    }

    public Road getRoad(String code) {
        return null;
    }

    public Intersection getIntersection(String code) {
        return null;
    }

    public void validateNetwork() throws InvalidPlacementException {
    
    }
}
