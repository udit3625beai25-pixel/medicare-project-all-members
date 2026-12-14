package medicare;
import java.util.*;
public class AppointmentService {
 private final AppointmentRepository repo; private final PatientService patients; private final DoctorService doctors;
 public AppointmentService(AppointmentRepository r,PatientService p,DoctorService d){repo=r;patients=p;doctors=d;}
 public Appointment book(String patientId,String doctorId,String date,String time){patients.find(patientId);doctors.find(doctorId);Appointment a=new Appointment(IdGenerator.next("A"),patientId,doctorId,date,time);repo.save(a);return a;}
 public List<Appointment> all(){return repo.findAll();}
}
