import java.util.List;
import java.util.ArrayList;

public class Radar implements EnforcementUnit {
      private Road road;
    private double positionMeters;
    private double toleranceKmh;
    
    public Radar(Road road, double positionMeters, double toleranceKmh){
    this.road = road;
    this.positionMeters = positionMeters;
    this.toleranceKmh = toleranceKmh;    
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
        if (vehicle instanceof EmergencyVehicle) {
    return offences;
    }
        
        if (vehicle.getCurrentRoad() != road) {
            return offences;
        }
        
        double currentPosition = vehicle.getPositionMeters();
        double distancePerSecond = vehicle.getEffectiveSpeedKmh() * 1000 / 3600;
        double previousPosition = currentPosition - distancePerSecond;

        if (previousPosition < positionMeters && currentPosition >= positionMeters) {
            
        double measuredSpeed = vehicle.getEffectiveSpeedKmh();
        double legalSpeed = vehicle.getLegalSpeed(road);
        
        if (measuredSpeed>legalSpeed+toleranceKmh){
            Offence offence = new Offence(second, vehicle, road, OffenceType.SPEEDING, this, measuredSpeed);
            offences.add(offence);
        }
        
    }
    return offences;
 }
}
