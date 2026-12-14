
package medicare;

public class Doctor extends Person {

    private String specialization;
    private double consultationFee;

    public Doctor(String id, String name, String phone, String specialization, double fee) {
        super(id, name, phone);
        this.specialization = specialization;
        this.consultationFee = fee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public String getRole() {
        return "Doctor";
    }

    @Override
    public String toString() {
        return id + " | Dr. " + name + " | " + specialization
                + " | Fee: ₹" + consultationFee + " | " + phone;
    }
}
