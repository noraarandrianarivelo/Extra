package patient.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import patient.model.SituationMatrimoniale;

@Repository
public class SituationMatrimonialeRepositoryImpl implements SituationMatrimonialeRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public SituationMatrimonialeRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<SituationMatrimoniale> rowMapper = new RowMapper<SituationMatrimoniale>() {
        @Override
        public SituationMatrimoniale mapRow(ResultSet rs, int rowNum) throws SQLException {
            SituationMatrimoniale situationMatrimoniale = new SituationMatrimoniale();
            situationMatrimoniale.setId_situation_matrimoniale(rs.getInt("id_situation_matrimoniale"));
            situationMatrimoniale.setLibelle(rs.getString("libelle"));
            return situationMatrimoniale;
        }
    };

    @Override
    public List<SituationMatrimoniale> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM situation_matrimoniale ORDER BY id_situation_matrimoniale", rowMapper);
    }

    @Override
    public Optional<SituationMatrimoniale> findById(int id) {
        List<SituationMatrimoniale> result = jdbcTemplate.query(
                "SELECT * FROM situation_matrimoniale WHERE id_situation_matrimoniale = ?", rowMapper, id);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    @Override
    public void save(SituationMatrimoniale situationMatrimoniale) {
        jdbcTemplate.update(
                "INSERT INTO situation_matrimoniale (libelle) VALUES (?)",
                situationMatrimoniale.getLibelle());
    }

    @Override
    public void update(SituationMatrimoniale situationMatrimoniale) {
        jdbcTemplate.update(
                "UPDATE situation_matrimoniale SET libelle = ? WHERE id_situation_matrimoniale = ?",
                situationMatrimoniale.getLibelle(), situationMatrimoniale.getId_situation_matrimoniale());
    }

    @Override
    public void deleteById(int id) {
        jdbcTemplate.update(
                "DELETE FROM situation_matrimoniale WHERE id_situation_matrimoniale = ?", id);
    }
}