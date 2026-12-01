package patient.service;

import java.util.List;
import java.util.Optional;

import patient.model.SituationMatrimoniale;

public interface SituationMatrimonialeService {

    List<SituationMatrimoniale> getAllSituationsMatrimoniales();

    Optional<SituationMatrimoniale> getSituationMatrimonialeById(int id);

    void saveSituationMatrimoniale(SituationMatrimoniale situationMatrimoniale);

    void updateSituationMatrimoniale(SituationMatrimoniale situationMatrimoniale);

    void deleteSituationMatrimonialeById(int id);
}