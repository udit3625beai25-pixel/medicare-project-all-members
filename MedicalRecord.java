package medicare;
public class MedicalRecord {
    private String id,patientId,doctorId,diagnosis,notes,date;
    public MedicalRecord(String id,String patientId,String doctorId,String diagnosis,String notes,String date){this.id=id;this.patientId=patientId;this.doctorId=doctorId;this.diagnosis=diagnosis;this.notes=notes;this.date=date;}
    public String getId(){return id;} public String getPatientId(){return patientId;}
    public String toString(){return id+" | Patient: "+patientId+" | Doctor: "+doctorId+" | "+diagnosis+" | "+date+" | "+notes;}
}
