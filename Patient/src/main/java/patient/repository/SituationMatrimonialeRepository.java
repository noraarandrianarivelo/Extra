package patient.repository;

import java.util.*;
import patient.model.SituationMatrimoniale;

public interface  SituationMatrimonialeRepository {
    List<SituationMatrimoniale> findAll();

    Optional<SituationMatrimoniale> findById(int id);

    void save(SituationMatrimoniale situationMatrimoniale);

    void update(SituationMatrimoniale utilisateur);

    void deleteById(int id);
}
