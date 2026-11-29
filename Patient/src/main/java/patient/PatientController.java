package patient.Controller;

import java.util.List;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.view.ModelAndView;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;
import patient.service.PatientService;

import patient.model.Patient;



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
}
