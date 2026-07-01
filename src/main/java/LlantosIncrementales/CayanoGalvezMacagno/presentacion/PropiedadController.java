package LlantosIncrementales.CayanoGalvezMacagno.presentacion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Persona;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.Propiedad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.TipoPropiedad;
import LlantosIncrementales.CayanoGalvezMacagno.excepciones.PropiedadDuplicadaException;
import LlantosIncrementales.CayanoGalvezMacagno.servicios.IPersonaService;
import LlantosIncrementales.CayanoGalvezMacagno.servicios.IPropiedadService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/propiedades")
public class PropiedadController {

    @Autowired
    private IPropiedadService propiedadService;

    @Autowired
    private IPersonaService personaService;

    @ModelAttribute("tiposPropiedad")
    public TipoPropiedad[] tiposPropiedad() {
        return TipoPropiedad.values();
    }

    @ModelAttribute("estadosDisponibilidad")
    public EstadoDisponibilidad[] estadosDisponibilidad() {
        return EstadoDisponibilidad.values();
    }

    @GetMapping
    public String listar(@ModelAttribute("buscarForm") PropiedadBuscarForm buscarForm, Model model) {
        model.addAttribute("propiedades", propiedadService.buscarConFiltros(
                buscarForm.getDireccion(), buscarForm.getCiudad(),
                buscarForm.getTipo(), buscarForm.getEstado()));
        return "propiedades/listar";
    }

    @PostMapping("/buscar")
    public String buscar(@ModelAttribute("buscarForm") PropiedadBuscarForm buscarForm, Model model) {
        model.addAttribute("propiedades", propiedadService.buscarConFiltros(
                buscarForm.getDireccion(), buscarForm.getCiudad(),
                buscarForm.getTipo(), buscarForm.getEstado()));
        return "propiedades/listar";
    }

    @GetMapping("/alta")
    public String altaForm(Model model) {
        model.addAttribute("formBean", new PropiedadForm());
        model.addAttribute("personas", personaService.listarPersonasActivas());
        return "propiedades/alta";
    }

    @PostMapping("/alta")
    public String altaSubmit(@ModelAttribute("formBean") @Valid PropiedadForm formBean,
                             BindingResult result,
                             @RequestParam String action,
                             ModelMap modelo,
                             RedirectAttributes redirectAttributes) {
        if ("Cancelar".equals(action)) {
            return "redirect:/propiedades";
        }

        if (result.hasErrors()) {
            modelo.addAttribute("personas", personaService.listarPersonasActivas());
            return "propiedades/alta";
        }

        try {
            Persona propietario = formBean.getIdPropietario() != null
                ? personaService.buscarPorId(formBean.getIdPropietario()) : null;
            Propiedad propiedad = formBean.toPojo(propietario);
            propiedadService.crear(propiedad);
            redirectAttributes.addFlashAttribute("mensaje", "Propiedad dada de alta correctamente");
            return "redirect:/propiedades";
        } catch (PropiedadDuplicadaException e) {
            result.rejectValue("direccion", "duplicado", e.getMessage());
            modelo.addAttribute("personas", personaService.listarPersonasActivas());
            return "propiedades/alta";
        }
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        Propiedad propiedad = propiedadService.buscarPorId(id);
        model.addAttribute("formBean", new PropiedadForm(propiedad));
        model.addAttribute("personas", personaService.listarPersonasActivas());
        return "propiedades/editar";
    }

    @PostMapping("/editar")
    public String editarSubmit(@ModelAttribute("formBean") @Valid PropiedadForm formBean,
                               BindingResult result,
                               @RequestParam String action,
                               ModelMap modelo,
                               RedirectAttributes redirectAttributes) {
        if ("Cancelar".equals(action)) {
            return "redirect:/propiedades";
        }

        if (result.hasErrors()) {
            modelo.addAttribute("personas", personaService.listarPersonasActivas());
            return "propiedades/editar";
        }

        try {
            Persona propietario = formBean.getIdPropietario() != null
                ? personaService.buscarPorId(formBean.getIdPropietario()) : null;
            Propiedad datos = formBean.toPojo(propietario);
            propiedadService.actualizar(formBean.getId(), datos);
            redirectAttributes.addFlashAttribute("mensaje", "Propiedad modificada correctamente");
            return "redirect:/propiedades";
        } catch (PropiedadDuplicadaException e) {
            result.rejectValue("direccion", "duplicado", e.getMessage());
            modelo.addAttribute("personas", personaService.listarPersonasActivas());
            return "propiedades/editar";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            propiedadService.eliminarLogico(id);
            redirectAttributes.addFlashAttribute("mensaje", "Propiedad eliminada correctamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo eliminar la propiedad: " + e.getMessage());
        }
        return "redirect:/propiedades";
    }
}
