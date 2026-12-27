import java.util.List;
import java.util.ArrayList;


public class Placement {
    private List<EnforcementUnit> units;
    
    public Placement() {
        units = new ArrayList<EnforcementUnit>();
    }

    public void addUnit(EnforcementUnit unit) throws InvalidPlacementException {
        
        if (unit == null) {
        throw new InvalidPlacementException("Unit cannot be null");
      }
   
         units.add(unit);
    }

    public void validate(District district) throws InvalidPlacementException {
        
        for(EnforcementUnit unit : this.units){
            Road road = unit.getRoad();
            if ( !district.getRoads().contains(road))
            throw new InvalidPlacementException("Road does not belong to district"); 
        
            if (!road.isValidPosition(unit.getPositionMeters()))
            throw new InvalidPlacementException("Invalid unit position on road " + road.getCode());
        
            if( unit instanceof RedLightCamera){
                if (unit.getPositionMeters() != road.getLengthMeters() || !(road.getEnd() instanceof TrafficLightIntersection))
                throw new InvalidPlacementException("Invalid red light camera placement ");
            }
    }
    }   

    public List<EnforcementUnit> getUnitsOnRoad(Road road) {
        List<EnforcementUnit> result = new ArrayList<EnforcementUnit>();

     for (EnforcementUnit unit : units) {
        if (unit.getRoad() == road) {
            result.add(unit);
        }
    
     }
        return result;
    }
}