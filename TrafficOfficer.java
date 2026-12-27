public class TrafficOfficer extends PoliceOfficer {
 private Vehicle authorizedVehicle;
 private int authorizationSecond = -1;
 
 public TrafficOfficer(String name, String badgeNumber) {
        super(name, badgeNumber);
    }
    
 public Vehicle authorizeNextVehicle(OfficerIntersection intersection, int second) {
        
        if (second == authorizationSecond) {
            return authorizedVehicle;
        }
        
        authorizationSecond = second;
        authorizedVehicle = null;
        
        for (Road road : intersection.getIncomingRoads()) {
            Vehicle head = intersection.getNextVehicle(road);
            
            if (head == null || head instanceof EmergencyVehicle) {
                continue;     // emergency vehicles cross without authorisation
            }
            
            if (authorizedVehicle == null || head.getQueueArrivalSecond() < authorizedVehicle.getQueueArrivalSecond()) {
                authorizedVehicle = head;
            }   // on a tie the road examined first is kept
        }
        
        return authorizedVehicle;
    }

 public boolean isAuthorized(Vehicle vehicle) {
        return vehicle != null && vehicle == authorizedVehicle;
    }
    
 public void reset() {
        authorizedVehicle = null;
        authorizationSecond = -1;
    }   
}
