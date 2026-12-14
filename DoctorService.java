
package medicare;

import java.util.*;

public class DoctorService {

    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo) {
        this.repo = repo;
    }

    public Doctor add(String name, String phone, String specialization, double fee) {

        ValidationUtil.required(name, "Name");
        ValidationUtil.positive(fee, "Fee");

        Doctor d = new Doctor(
                IdGenerator.next("D"),
                name,
                phone,
                specialization,
                fee
        );

        repo.save(d);

        return d;
    }

    public Doctor find(String id) {
        return repo.findById(id);
    }

    public List<Doctor> all() {
        return repo.findAll();
    }

    public int count() {
        return repo.count();
    }
}
