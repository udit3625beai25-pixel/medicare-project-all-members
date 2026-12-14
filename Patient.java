package medicare;

public class Patient extends Person {

    private int age;
    private String gender, illness;

    public Patient(String id, String name, String phone, int age, String gender, String illness) {
        super(id, name, phone);

        this.age = age;
        this.gender = gender;
        this.illness = illness;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getIllness() {
        return illness;
    }

    public String getRole() {
        return "Patient";
    }

    
    public String toString() {
        return id + " | " + name + " | " + phone + " | Age: " + age
                + " | " + gender + " | " + illness;
    }
}

