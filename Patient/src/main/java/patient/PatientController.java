package patient.Controller;

import java.util.List;
import java.util.Optional;

import mg.itu.annotation.ApiRest;
import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.view.ModelAndView;
import org.springframework.context.ApplicationContext;
import patient.service.PatientService;
import patient.service.SituationMatrimonialeService;
import patient.model.Patient;
import patient.model.SituationMatrimoniale;
import patient.service.OrderProducer;



@Controller
public class PatientController {
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView salama() {
        ModelAndView modelAndView = new ModelAndView("home");
        return modelAndView;
    }

    @UrlMapping(value = "/patients", method = "GET")
    public ModelAndView listePatients(ApplicationContext applicationContext) {

        List<Patient> patients = applicationContext.getBean(PatientService.class).getAllPatients();

        ModelAndView mv = new ModelAndView("listePatient");
        mv.addAttribut("patients", patients);

        return mv;
    }

    @UrlMapping(value = "/patient", method = "GET")
    public ModelAndView fichePatient(ApplicationContext applicationContext, int id) {

        Optional<Patient> patient = applicationContext.getBean(PatientService.class).getPatientById(id);
        List<SituationMatrimoniale> listeSituationMatrimoniale = applicationContext.getBean(SituationMatrimonialeService.class).getAllSituationsMatrimoniales();

        ModelAndView mv = new ModelAndView("fichePatient");
        mv.addAttribut("patient", patient.orElse(null));
        mv.addAttribut("listeSituationMatrimoniale", listeSituationMatrimoniale);

        return mv;
    }

    @UrlMapping(value = "/modifierPatient", method = "GET")
    public ModelAndView formulaireModificationPatient(ApplicationContext applicationContext, int id) {
        Optional<Patient> patient = applicationContext.getBean(PatientService.class).getPatientById(id);
        if (patient.isEmpty()) {
            ModelAndView mv = new ModelAndView("fichePatient");
            mv.addAttribut("patient", null);
            return mv;
        }

        ModelAndView mv = new ModelAndView("ajoutPatient");
        mv.addAttribut("patient", patient.get());
        mv.addAttribut("listeSituationMatrimoniale", applicationContext
                .getBean(SituationMatrimonialeService.class).getAllSituationsMatrimoniales());
        return mv;
    }

    @UrlMapping(value = "/nouveauPatient", method = "GET")
    public ModelAndView formulaireAjoutPatient(ApplicationContext applicationContext) {
        ModelAndView mv = new ModelAndView("ajoutPatient");
        mv.addAttribut("listeSituationMatrimoniale", applicationContext
                .getBean(SituationMatrimonialeService.class).getAllSituationsMatrimoniales());
        return mv;
    }

    @UrlMapping(value = "/traitementNouveauPatient", method = "POST")
    public ModelAndView ajouterPatient(
            ApplicationContext applicationContext,
            String nom,
            String prenom,
            String sexe,
            String domicile,
            String lieu_naissance,
            String date_naissance,
            int id_situation_matrimoniale,
            String telephone) {

        Patient patient = new Patient();
        patient.setNom(nom.trim());
        patient.setPrenom(prenom.trim());
        patient.setSexe(sexe);
        patient.setDomicile(domicile.trim());
        patient.setLieu_naissance(lieu_naissance.trim());
        patient.setDate_naissance(date_naissance);
        patient.setId_situation_matrimoniale(id_situation_matrimoniale);
        patient.setTelephone(telephone.trim());

        int newId = applicationContext.getBean(PatientService.class).savePatientAndReturnId(patient);

        ModelAndView mv = new ModelAndView("listePatient");
        mv.addAttribut("patients", applicationContext.getBean(PatientService.class).getAllPatients());
        mv.addAttribut("message", "Le patient a été ajouté avec succès.");

        OrderProducer orderProducer = applicationContext.getBean(OrderProducer.class);
        orderProducer.sendMessage("", "patient", String.valueOf(newId));
        return mv;
    }

    @UrlMapping(value = "/traitementModificationPatient", method = "POST")
    public ModelAndView modifierPatient(
            ApplicationContext applicationContext,
            int id,
            String nom,
            String prenom,
            String sexe,
            String domicile,
            String lieu_naissance,
            String date_naissance,
            int id_situation_matrimoniale,
            String telephone) {

        Patient patient = new Patient();
        patient.setId_patient(id);
        patient.setNom(nom.trim());
        patient.setPrenom(prenom.trim());
        patient.setSexe(sexe);
        patient.setDomicile(domicile.trim());
        patient.setLieu_naissance(lieu_naissance.trim());
        patient.setDate_naissance(date_naissance);
        patient.setId_situation_matrimoniale(id_situation_matrimoniale);
        patient.setTelephone(telephone.trim());

        applicationContext.getBean(PatientService.class).updatePatient(patient);

        ModelAndView mv = new ModelAndView("listePatient");
        mv.addAttribut("patients", applicationContext.getBean(PatientService.class).getAllPatients());
        mv.addAttribut("message", "Le patient a été modifié avec succès.");
        return mv;
    }

    @UrlMapping(value = "/supprimerPatient", method = "POST")
    public ModelAndView supprimerPatient(ApplicationContext applicationContext, int id) {
        applicationContext.getBean(PatientService.class).deletePatientById(id);

        ModelAndView mv = new ModelAndView("listePatient");
        mv.addAttribut("patients", applicationContext.getBean(PatientService.class).getAllPatients());
        mv.addAttribut("message", "Le patient a été supprimé avec succès.");
        return mv;
    }

    @ApiRest 
    @UrlMapping (value = "/apiPatients", method = "GET")
    public List<Patient> getAllPatients(ApplicationContext applicationContext) {
        return applicationContext.getBean(PatientService.class).getAllPatients();
    }

    @ApiRest 
    @UrlMapping (value = "/apiSituationsMatrimoniales", method = "GET")
    public List<SituationMatrimoniale> getAllSituationsMatrimoniales(ApplicationContext applicationContext) {
        return applicationContext.getBean(SituationMatrimonialeService.class).getAllSituationsMatrimoniales();
    }

}
