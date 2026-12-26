import java.util.List;
import java.util.ArrayList;


public class District {
    private String name;
    private List<Road> roads;
    private List<Intersection> intersections;

    public District(String name) {
        this.name = name;
        roads = new ArrayList<Road>();
        intersections = new ArrayList<Intersection>();
    }
<<<<<<< HEAD

    public List<Road> getRoads() {
        return new ArrayList<Road>(roads);
    }

    public List<Intersection> getIntersections() {
        return new ArrayList<Intersection>(intersections);
    }

    public String getName() {
        return name;
    }
    
    public void addIntersection(Intersection intersection) {     
        if (getIntersection(intersection.getCode()) != null) {
            throw new IllegalArgumentException( "Duplicate intersection " + intersection.getCode());
        }

        intersections.add(intersection);
=======
    
    public List<Road> getListRoads(){
        return roads;
    }
    
    public List<Intersection> getListIntersections(){
        return intersections;
    }
    
    public void addIntersection(Intersection intersection) {
>>>>>>> 4eed2fe4e386a297c65f7aa5661ac6b02cae1b45
    }

    public void addRoad(Road road) {
        
        if (getRoad(road.getCode()) != null) {
            throw new IllegalArgumentException("Duplicate road " + road.getCode());
        }
        
        if (!intersections.contains(road.getStart()) || !intersections.contains(road.getEnd())) {
            throw new IllegalArgumentException("Unknown end of road " + road.getCode());
        }
        
        roads.add(road);
        road.getStart().addOutgoingRoad(road);
        road.getEnd().addIncomingRoad(road);
    }

    public Road getRoad(String code) {
        
         for (Road road : roads) {
             
            if (road.getCode().equals(code)) {
                return road;
            }
            
        }
        return null;
    }

    public Intersection getIntersection(String code) {
        
        for (Intersection intersection : intersections) {
            
            if (intersection.getCode().equals(code)) {
                return intersection;
            }
            
        }
        return null;
    }

    public void validateNetwork() throws InvalidPlacementException {
<<<<<<< HEAD
        
         for (Road road : roads) {
            if (road.getLengthMeters() <= 0 || road.getSpeedLimitKmh() <= 0) {
                throw new InvalidPlacementException("Invalid length or limit on " + road.getCode());
            }
        }
        
        for (Intersection intersection : intersections) {
            
            if (intersection instanceof TrafficLightIntersection) {
                TrafficLightIntersection lights = (TrafficLightIntersection) intersection;
                
                for (Road road : lights.getIncomingRoads()) {
                    
                    boolean first = lights.getFirstLight().controls(road);
                    boolean second = lights.getSecondLight().controls(road);
                    
                    if (first == second) { // no light, or both
                        throw new InvalidPlacementException( road.getCode() + " must be controlled by exactly one light");
                    }
                }
            }
            
            if (intersection instanceof OfficerIntersection && ((OfficerIntersection) intersection).getTrafficOfficer() == null) {
                throw new InvalidPlacementException("No officer at " + intersection.getCode());
            }
        }
=======
    
>>>>>>> 4eed2fe4e386a297c65f7aa5661ac6b02cae1b45
    }
      
}
