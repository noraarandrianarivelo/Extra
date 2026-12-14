package patient.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import patient.model.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class PatientRepositoryImpl implements PatientRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public PatientRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Patient> rowMapper = new RowMapper<Patient>() {
        @Override
        public Patient mapRow(ResultSet rs, int rowNum) throws SQLException {
            Patient p = new Patient();
            p.setId_patient(rs.getInt("id_patient"));
            p.setNom(rs.getString("nom"));
            p.setPrenom(rs.getString(("prenom")));
            p.setSexe(rs.getString("sexe"));
            p.setDomicile(rs.getString("domicile"));
            p.setLieu_naissance(rs.getString("lieu_naissance"));
            p.setDate_naissance(rs.getDate("date_naissance").toString());
            p.setId_situation_matrimoniale(rs.getInt("id_situation_matrimoniale"));
            p.setTelephone(rs.getString("telephone"));
            return p;
        }
    };

    @Override
    public List<Patient> findAll() {
        return jdbcTemplate.query("SELECT * FROM patient ORDER BY id_patient", rowMapper);
    }

    @Override
    public Optional<Patient> findById(int id) {
        List<Patient> result = jdbcTemplate.query(
                "SELECT * FROM patient WHERE id_patient = ?", rowMapper, id);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    @Override
    public void save(Patient patient) {
        jdbcTemplate.update(
                "INSERT INTO patient (nom, prenom, sexe, domicile, lieu_naissance, date_naissance, "
                        + "id_situation_matrimoniale, telephone) VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                patient.getNom(), patient.getPrenom(), patient.getSexe(), patient.getDomicile(),
                patient.getLieu_naissance(), java.sql.Date.valueOf(patient.getDate_naissance()),
                patient.getId_situation_matrimoniale(), patient.getTelephone());
    }

    @Override
    public int saveAndReturnId(Patient patient) {
        String sql = "INSERT INTO patient (nom, prenom, sexe, domicile, lieu_naissance, date_naissance, "
                + "id_situation_matrimoniale, telephone) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, patient.getNom());
            ps.setString(2, patient.getPrenom());
            ps.setString(3, patient.getSexe());
            ps.setString(4, patient.getDomicile());
            ps.setString(5, patient.getLieu_naissance());
            ps.setDate(6, java.sql.Date.valueOf(patient.getDate_naissance()));
            ps.setInt(7, patient.getId_situation_matrimoniale());
            ps.setString(8, patient.getTelephone());

            return ps;
        }, keyHolder);

        return keyHolder.getKeys().get("id_patient") instanceof Number
        ? ((Number) keyHolder.getKeys().get("id_patient")).intValue()
        : 0;
    }

    @Override
    public void update(Patient patient) {
        jdbcTemplate.update(
                "UPDATE patient SET nom = ?, prenom = ?, sexe = ?, domicile = ?, lieu_naissance = ?, "
                        + "date_naissance = ?, id_situation_matrimoniale = ?, telephone = ? "
                        + "WHERE id_patient = ?",
                patient.getNom(), patient.getPrenom(), patient.getSexe(), patient.getDomicile(),
                patient.getLieu_naissance(), java.sql.Date.valueOf(patient.getDate_naissance()),
                patient.getId_situation_matrimoniale(), patient.getTelephone(), patient.getId_patient());
    }

    @Override
    public void deleteById(int id) {
        jdbcTemplate.update("DELETE FROM patient WHERE id_patient = ?", id);
    }
}