
package medicare;

import java.util.*;

public class PatientService {

    private final PatientRepository repo;

    public PatientService(PatientRepository repo) {
        this.repo = repo;
    }

    public Patient register(String name, String phone, int age, String gender, String illness) {

        ValidationUtil.required(name, "Name");
        ValidationUtil.required(phone, "Phone");
        ValidationUtil.positive(age, "Age");

        Patient p = new Patient(
                IdGenerator.next("P"),
                name,
                phone,
                age,
                gender,
                illness
        );

        repo.save(p);

        return p;
    }

    public Patient find(String id) {
        return repo.findById(id);
    }

    public List<Patient> all() {
        return repo.findAll();
    }

    public int count() {
        return repo.count();
    }
}
