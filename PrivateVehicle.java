import java.util.List;

public class PrivateVehicle extends Vehicle {
    
    public PrivateVehicle(String registration,double maxSpeedKmh,double usualSpeedKmh,List<Road> itinerary,boolean runsRedLights) { 
        super(registration, maxSpeedKmh, usualSpeedKmh, itinerary, runsRedLights);
    }
    
    @Override
    public double getLegalSpeed(Road road) {
        return road.getLegalSpeed(this);
    }
}
