package medicare;
import java.util.*;
public class AppointmentRepository {
 private final List<Appointment> data=new ArrayList<>();
 public void save(Appointment a){data.add(a);} public List<Appointment> findAll(){return new ArrayList<>(data);} public int count(){return data.size();}
}
