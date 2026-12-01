package patient.model;

public class SituationMatrimoniale {
    private int id_situation_matrimoniale;
    private String libelle;
    
    public SituationMatrimoniale() {
    }

    public SituationMatrimoniale(int id_situation_matrimoniale, String libelle) {
        this.id_situation_matrimoniale = id_situation_matrimoniale;
        this.libelle = libelle;
    }

    public int getId_situation_matrimoniale() {
        return id_situation_matrimoniale;
    }

    public void setId_situation_matrimoniale(int id_situation_matrimoniale) {
        this.id_situation_matrimoniale = id_situation_matrimoniale;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    
}
