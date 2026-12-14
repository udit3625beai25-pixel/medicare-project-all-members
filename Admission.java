package medicare;
public class Admission {
    private String id,patientId,roomId,admissionDate,dischargeDate;
    public Admission(String id,String patientId,String roomId,String date){this.id=id;this.patientId=patientId;this.roomId=roomId;this.admissionDate=date;this.dischargeDate="Not discharged";}
    public String getId(){return id;} public String getPatientId(){return patientId;} public String getRoomId(){return roomId;} public String getDischargeDate(){return dischargeDate;} public void discharge(String date){dischargeDate=date;}
    public String toString(){return id+" | Patient: "+patientId+" | Room: "+roomId+" | Admitted: "+admissionDate+" | Discharged: "+dischargeDate;}
}
