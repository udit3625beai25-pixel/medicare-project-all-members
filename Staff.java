
package medicare;

public class Staff extends Person {

    private String designation;
    private double salary;

    public Staff(String id, String name, String phone, String designation, double salary) {

        super(id, name, phone);

        this.designation = designation;
        this.salary = salary;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public String getRole() {
        return "Staff";
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + designation + " | Salary: ₹" + salary;
    }
}
