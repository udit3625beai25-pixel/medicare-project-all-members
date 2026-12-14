package medicare;
public class Prescription {
    private String id,patientId,doctorId,medicine, instructions;
    public Prescription(String id,String patientId,String doctorId,String medicine,String instructions){this.id=id;this.patientId=patientId;this.doctorId=doctorId;this.medicine=medicine;this.instructions=instructions;}
    public String getId(){return id;} public String getPatientId(){return patientId;}
    public String toString(){return id+" | Patient: "+patientId+" | Doctor: "+doctorId+" | "+medicine+" | "+instructions;}
}
