import java.util.List;
import java.util.ArrayList;

public class RedLightCamera implements EnforcementUnit {
    
    private Road road;
    private double positionMeters;

    public RedLightCamera(Road road, double positionMeters) {
        this.road = road;
        this.positionMeters = positionMeters;
    }
    
    @Override
    public Road getRoad() {
        return road;
    }

    @Override
    public double getPositionMeters() {
        return positionMeters;
    }

    @Override
    public List<Offence> detect(Vehicle vehicle, int second) {

        List<Offence> offences = new ArrayList<Offence>();

        if (vehicle.getCurrentRoad() != road) {
            return offences;
        }

        double currentPosition = vehicle.getPositionMeters();

        double distancePerSecond = vehicle.getEffectiveSpeedKmh() * 1000 / 3600;

        double previousPosition = currentPosition - distancePerSecond;

        if (previousPosition < positionMeters && currentPosition >= positionMeters) {

            if (road.getEnd() instanceof TrafficLightIntersection) {

                TrafficLightIntersection intersection = (TrafficLightIntersection) road.getEnd();

                TrafficLight light = intersection.getLight(road);

                if (light != null && light.getColor() == LightColor.RED && vehicle.runsRedLights() && !(vehicle instanceof EmergencyVehicle)) {

                    Offence offence = new Offence(second,vehicle,road,OffenceType.RED_LIGHT,this,null);
                    offences.add(offence);
                }
            }
        }

        return offences;
    }
}

