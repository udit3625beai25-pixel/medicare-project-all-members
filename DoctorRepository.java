package medicare;

import java.util.*;

public class DoctorRepository {

    private final Map<String, Doctor> data = new LinkedHashMap<>();

    public void save(Doctor d) {

        if (data.containsKey(d.getId())) {
            throw new DuplicateRecordException("Doctor ID already exists.");
        }

        data.put(d.getId(), d);
    }

    public Doctor findById(String id) {

        Doctor d = data.get(id);

        if (d == null) {
            throw new RecordNotFoundException("Doctor not found: " + id);
        }

        return d;
    }

    public List<Doctor> findAll() {
        return new ArrayList<>(data.values());
    }

    public int count() {
        return data.size();
    }
}
