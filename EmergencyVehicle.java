import java.util.List;

public class EmergencyVehicle extends Vehicle {
    boolean runsRedLights= true;
    public EmergencyVehicle(String registration,double maxSpeedKmh,double usualSpeedKmh,List<Road> itinerary,boolean runsRedLights) { 
        super(registration, maxSpeedKmh, usualSpeedKmh, itinerary, runsRedLights);
    }
    
    @Override
    public double getLegalSpeed(Road road) {
    return road.getLegalSpeed(this);
}

    public boolean isEmergency() {
        return true;
    }
}
