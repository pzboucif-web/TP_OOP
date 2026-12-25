import java.util.List;

public abstract class Vehicle {
    private String registration;
    private double maxSpeedKmh;
    private double usualSpeedKmh;
    private List<Road> itinerary;
    private int itineraryIndex;
    private Road currentRoad;
    private double positionMeters;
    private int queueArrivalSecond;
    private boolean runsRedLights;
    
    public double getEffectiveSpeedKmh() {
        return 0;
    }

    public abstract double getLegalSpeed(Road road);

    public Road getNextRoad() {
        return null;
    }

    public boolean hasNextRoad() {
        return false;
    }

    public void moveOneSecond() {
    }

    public void enterRoad(Road road) {
    }

    public void validateItinerary(District district)
        throws InvalidItineraryException {
    }

    public void validateSpeed()
        throws InvalidSpeedException {
    }

}
