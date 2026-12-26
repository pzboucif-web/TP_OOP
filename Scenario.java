import java.util.List;
import java.util.ArrayList;

public class Scenario {
    private List<Vehicle> vehicles;
    public Scenario(){
        this.vehicles = new ArrayList<Vehicle>();
    }
    
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public List<Vehicle> getVehicles() {
    return new ArrayList<Vehicle>(vehicles);
    }

    public void validate(District district) throws InvalidItineraryException, InvalidSpeedException {
        for(Vehicle vehicle : vehicles){
            vehicle.validateItinerary(district);
            vehicle.validateSpeed();
        }
    }
}
