import java.util.List;
import java.util.ArrayList;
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
    private boolean itineraryFinished;
    
    public Vehicle(String registration,double maxSpeedKmh,double usualSpeedKmh,List<Road> itinerary,boolean runsRedLights){
        this.registration = registration;
        this.maxSpeedKmh = maxSpeedKmh;
        this.usualSpeedKmh = usualSpeedKmh;
        this.itinerary = new ArrayList<Road>(itinerary);
        this.itineraryIndex = 0;
        this.currentRoad=null;
        this.positionMeters = 0;
        this.queueArrivalSecond = -1;
        this.runsRedLights = runsRedLights;
        this.itineraryFinished = false;
        
    }
    
    public String getRegistration() {
    return registration;
}

    public double getMaxSpeedKmh() {
    return maxSpeedKmh;
}
    
    public double getUsualSpeedKmh() {
    return usualSpeedKmh;
}

    public List<Road> getItinerary() {
    return new ArrayList<Road>(itinerary);
}

    public int getItineraryIndex() {
    return itineraryIndex;
}
   
    public double getPositionMeters() {
    return positionMeters;
}

    public Road getCurrentRoad() {
    return currentRoad;
}

    public int getQueueArrivalSecond() {
    return queueArrivalSecond;
}

    public boolean runsRedLights() {
    return runsRedLights;
}

    public double getEffectiveSpeedKmh() {
        if (usualSpeedKmh>maxSpeedKmh) return maxSpeedKmh;
        else return usualSpeedKmh;
}
    
    public abstract double getLegalSpeed(Road road);

    public boolean hasNextRoad() {
    if (itineraryFinished) return false;

    if (currentRoad == null) return !itinerary.isEmpty();

    return itineraryIndex + 1 < itinerary.size();
}

    public Road getNextRoad() {
        if (!hasNextRoad()){
            return null;
        }
        if (currentRoad == null){
            return itinerary.get(0);
        }
        return itinerary.get(itineraryIndex +1);
}

    public void finishItinerary() {
    currentRoad = null;
    positionMeters = 0;
    queueArrivalSecond = -1;
    itineraryFinished = true;
}

public boolean hasFinishedItinerary() {
    return itineraryFinished;
}

    public void moveOneSecond(int second) {
        if (queueArrivalSecond != -1) {
        return;
    }
        if (currentRoad == null) {
        return;
    }
    double speed = getEffectiveSpeedKmh();
    double distance = speed * 1000 / 3600;
    double newPosition = positionMeters + distance;
    if (newPosition>= currentRoad.getLengthMeters()){
        queueArrivalSecond= second;
        currentRoad.getEnd().addVehicleToQueue(this, currentRoad, second);
        positionMeters = currentRoad.getLengthMeters();
    }
    else{
        positionMeters = newPosition;
        
    }
        
}

   public void enterRoad(Road road) throws InvalidItineraryException {
    Road nextRoad = getNextRoad();

    if (nextRoad == null || road != nextRoad) {
        throw new InvalidItineraryException("Invalid next road");
    }

    if (currentRoad == null) {
        itineraryIndex = 0;
    } else {
        itineraryIndex++;
    }

    currentRoad = road;
    positionMeters = 0;
    queueArrivalSecond = -1;
}

    public void validateItinerary(District district) throws InvalidItineraryException {
    if(itinerary.isEmpty())  throw new InvalidItineraryException("Empty itinerary");
    
    for (int i=0;i<itinerary.size();i++){
        if (!district.getListRoads().contains(itinerary.get(i))) {
     throw new InvalidItineraryException("Road does not belong to district");
     }
    }
    
    for (int i = 0; i < itinerary.size() - 1; i++) {
     if(itinerary.get(i).getEnd() != itinerary.get(i+1).getStart()) throw new InvalidItineraryException("Invalide itinerary");
    }
}

    public void validateSpeed() throws InvalidSpeedException {
        if (usualSpeedKmh<=0 || usualSpeedKmh>maxSpeedKmh){
            throw new InvalidSpeedException("Usual speed invalid for the vehicule : "+registration);
        }
}

}
