public class TrafficLightIntersection extends Intersection {
  private TrafficLight firstLight;
    private TrafficLight secondLight;
    private int phaseStartSecond;

    public TrafficLightIntersection() {
        firstLight = new TrafficLight();
        secondLight = new TrafficLight();
    }

    public void updateLights(int second) {
    }

    public boolean canCross(
        Vehicle vehicle, Road incomingRoad, int second
    ) {
        return false;
    }

    public Vehicle selectNextVehicle(int second) {
        return null;
    }
}
