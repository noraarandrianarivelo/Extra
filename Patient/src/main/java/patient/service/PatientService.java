package patient.service;

import java.util.List;
import java.util.Optional;
import patient.model.Patient;

public interface PatientService {

    List<Patient> getAllPatients();

    Optional<Patient> getPatientById(int id);

    void savePatient(Patient patient);

    int savePatientAndReturnId(Patient patient);

    void updatePatient(Patient patient);

    void deletePatientById(int id);
}