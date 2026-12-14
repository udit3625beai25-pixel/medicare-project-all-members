package medicare;
public class Appointment {
    private String id,patientId,doctorId,date,time,status;
    public Appointment(String id,String patientId,String doctorId,String date,String time){this.id=id;this.patientId=patientId;this.doctorId=doctorId;this.date=date;this.time=time;this.status="Booked";}
    public String getId(){return id;} public String getPatientId(){return patientId;} public String getDoctorId(){return doctorId;} public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    public String toString(){return id+" | Patient: "+patientId+" | Doctor: "+doctorId+" | "+date+" "+time+" | "+status;}
}
