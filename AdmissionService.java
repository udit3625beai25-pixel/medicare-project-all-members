package medicare;
public class AdmissionService {
 private final HospitalRepository repo; private final PatientService patients;
 public AdmissionService(HospitalRepository r,PatientService p){repo=r;patients=p;}
 public Admission admit(String patientId,String roomId,String date){patients.find(patientId);Room found=null;for(Room r:repo.rooms)if(r.getId().equalsIgnoreCase(roomId))found=r;if(found==null)throw new RecordNotFoundException("Room not found.");if(found.isOccupied())throw new InvalidInputException("Room is already occupied.");found.setOccupied(true);Admission a=new Admission(IdGenerator.next("AD"),patientId,roomId,date);repo.admissions.add(a);return a;}
}
