package patient.Controller;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;
import mg.itu.view.ModelAndView;

@Controller
public class PatientController {
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView salama() {
        ModelAndView modelAndView = new ModelAndView("salama");
        return modelAndView;
    }
}
