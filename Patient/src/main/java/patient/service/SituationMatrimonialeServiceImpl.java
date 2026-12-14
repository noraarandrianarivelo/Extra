package patient.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import patient.model.SituationMatrimoniale;
import patient.repository.SituationMatrimonialeRepository;

@Service
public class SituationMatrimonialeServiceImpl implements SituationMatrimonialeService {

    private final SituationMatrimonialeRepository situationMatrimonialeRepository;

    @Autowired
    public SituationMatrimonialeServiceImpl(SituationMatrimonialeRepository situationMatrimonialeRepository) {
        this.situationMatrimonialeRepository = situationMatrimonialeRepository;
    }

    @Override
    public List<SituationMatrimoniale> getAllSituationsMatrimoniales() {
        return situationMatrimonialeRepository.findAll();
    }

    @Override
    public Optional<SituationMatrimoniale> getSituationMatrimonialeById(int id) {
        return situationMatrimonialeRepository.findById(id);
    }

    @Override
    public void saveSituationMatrimoniale(SituationMatrimoniale situationMatrimoniale) {
        situationMatrimonialeRepository.save(situationMatrimoniale);
    }

    @Override
    public void updateSituationMatrimoniale(SituationMatrimoniale situationMatrimoniale) {
        situationMatrimonialeRepository.update(situationMatrimoniale);
    }

    @Override
    public void deleteSituationMatrimonialeById(int id) {
        situationMatrimonialeRepository.deleteById(id);
    }
}