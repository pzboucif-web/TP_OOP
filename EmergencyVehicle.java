public class EmergencyVehicle extends Vehicle {
     @Override
    public double getLegalSpeed(Road road) {
        return 0;
    }

    public boolean isEmergency() {
        return false;
    }
}
