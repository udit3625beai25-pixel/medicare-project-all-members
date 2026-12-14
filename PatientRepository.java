
package medicare;

import java.util.*;

public class PatientRepository {

    private final Map<String, Patient> data = new LinkedHashMap<>();

    public void save(Patient p) {

        if (data.containsKey(p.getId())) {
            throw new DuplicateRecordException("Patient ID already exists.");
        }

        data.put(p.getId(), p);
    }

    public Patient findById(String id) {

        Patient p = data.get(id);

        if (p == null) {
            throw new RecordNotFoundException("Patient not found: " + id);
        }

        return p;
    }

    public List<Patient> findAll() {
        return new ArrayList<>(data.values());
    }

    public int count() {
        return data.size();
    }
}
