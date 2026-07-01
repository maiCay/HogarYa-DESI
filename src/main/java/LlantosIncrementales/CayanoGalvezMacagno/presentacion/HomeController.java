package LlantosIncrementales.CayanoGalvezMacagno.presentacion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import LlantosIncrementales.CayanoGalvezMacagno.servicios.IPropiedadService;

@Controller
public class HomeController {

    @Autowired
    private IPropiedadService propiedadService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("propiedades", propiedadService.listarTodas());
        return "index";
    }
}
