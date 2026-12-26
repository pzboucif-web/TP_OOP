public class TrafficLightIntersection extends Intersection {
  private TrafficLight firstLight;
  private TrafficLight secondLight;
  private int phaseStartSecond;
  
  private static final int GREEN_SECONDS = 30;
  private static final int ORANGE_SECONDS = 5;

    public TrafficLightIntersection(String code, String name) {
        super(code, name);
        firstLight = new TrafficLight(LightColor.GREEN);
        secondLight = new TrafficLight(LightColor.RED);
    }
    
     public TrafficLight getFirstLight() {
        return firstLight;
    }

    public TrafficLight getSecondLight() {
        return secondLight;
    }
    
    public TrafficLight getLight(Road road) {
         
        if (firstLight.controls(road)) {
            return firstLight;
        }
        
        if (secondLight.controls(road)) {
            return secondLight;
        }
        
        return null;
    }

    public void updateLights(int second) {
       TrafficLight active;
       TrafficLight other;
       
        if (firstLight.getColor() != LightColor.RED) {
            active = firstLight;
            other = secondLight;
        } else {
            active = secondLight;
            other = firstLight;
        }
        
        int elapsed = second - phaseStartSecond;
        
        if (elapsed >= GREEN_SECONDS + ORANGE_SECONDS) {
            active.setColor(LightColor.RED);
            other.setColor(LightColor.GREEN);
            phaseStartSecond = second;
        } else if (elapsed >= GREEN_SECONDS) {
            active.setColor(LightColor.ORANGE);
        } 
    }

    public boolean canCross(Vehicle vehicle, Road incomingRoad, int second) {
        
         if (vehicle == null || vehicle != getNextVehicle(incomingRoad)) {
            return false;
        }
        
         if (vehicle instanceof EmergencyVehicle || vehicle.runsRedLights()) {
            return true;
        }
        
        TrafficLight light = getLight(incomingRoad);
        return light != null && light.getColor() == LightColor.GREEN;
    }

    public Vehicle selectNextVehicle(int second) {
        return findNextAllowed(second);
    }
}
