package medicare;
public class MedicalRecordService {
 private final HospitalRepository repo; private final PatientService patients; private final DoctorService doctors;
 public MedicalRecordService(HospitalRepository r,PatientService p,DoctorService d){repo=r;patients=p;doctors=d;}
 public MedicalRecord add(String patientId,String doctorId,String diagnosis,String notes,String date){patients.find(patientId);doctors.find(doctorId);MedicalRecord m=new MedicalRecord(IdGenerator.next("MR"),patientId,doctorId,diagnosis,notes,date);repo.records.add(m);return m;}
}
