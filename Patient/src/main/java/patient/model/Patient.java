package patient.model;

import java.time.LocalDate;

public class Patient {
    private int id_patient;
    private String nom;
    private String prenom;
    private String sexe;
    private String domicile;
    private String lieu_naissance;
    private LocalDate date_naissance;
    private int id_situation_matrimoniale;
    private String telephone;

    public Patient() {
    }

    public int getId_patient() {
        return id_patient;
    }

    public void setId_patient(int id_patient) {
        this.id_patient = id_patient;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getDomicile() {
        return domicile;
    }

    public void setDomicile(String domicile) {
        this.domicile = domicile;
    }

    public String getLieu_naissance() {
        return lieu_naissance;
    }

    public void setLieu_naissance(String lieu_naissance) {
        this.lieu_naissance = lieu_naissance;
    }

    public LocalDate getDate_naissance() {
        return date_naissance;
    }

    public void setDate_naissance(LocalDate date_naissance) {
        this.date_naissance = date_naissance;
    }

    public int getId_situation_matrimoniale() {
        return id_situation_matrimoniale;
    }

    public void setId_situation_matrimoniale(int id_situation_matrimoniale) {
        this.id_situation_matrimoniale = id_situation_matrimoniale;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Patient(int id_patient, String nom, String prenom, String sexe, String domicile, String lieu_naissance,
            LocalDate date_naissance, int id_situation_matrimoniale, String telephone) {
        this.id_patient = id_patient;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.domicile = domicile;
        this.lieu_naissance = lieu_naissance;
        this.date_naissance = date_naissance;
        this.id_situation_matrimoniale = id_situation_matrimoniale;
        this.telephone = telephone;
    }

    
    


}