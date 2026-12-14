package patient.repository;

import java.util.List;
import java.util.Optional;
import patient.model.*;

public interface PatientRepository {

    List<Patient> findAll();

    Optional<Patient> findById(int id);

    void save(Patient patient);

    int saveAndReturnId(Patient patient);

    void update(Patient patient);

    void deleteById(int id);
}
