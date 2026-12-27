import java.util.List;
import java.util.ArrayList;

public class OffenceRegister {
    private List<Offence> reportedOffences;
    
    public OffenceRegister() {
        reportedOffences = new ArrayList<Offence>();
    }

    public void addOffence(Offence offence) {
        if(offence!=null){
            for(Offence existing: reportedOffences){
                if(existing.sameIdentity(offence))return;
            }
            reportedOffences.add(offence);
        }
        
    }

    public List<Offence> getAllOffences() {
        return new ArrayList<Offence>(reportedOffences);
    }

    public List<Offence> getOffencesByType(OffenceType type) {
        List<Offence> result = new ArrayList<Offence>();
        for(Offence offence: reportedOffences){
            if(offence.getType()==type) result.add(offence);
        }
        return result;
    }

    public List<Offence> getOffencesByVehicle(Vehicle vehicle) {
        List<Offence> result = new ArrayList<Offence>();
        for(Offence offence: reportedOffences){
            if(offence.getVehicle()==vehicle) result.add(offence);
        }
        return result;
    }

    public int countByType(OffenceType type) {
        List<Offence> offences = getOffencesByType( type);
        return offences.size();
    }
}