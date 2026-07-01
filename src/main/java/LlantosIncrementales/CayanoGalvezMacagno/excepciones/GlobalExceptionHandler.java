package LlantosIncrementales.CayanoGalvezMacagno.excepciones;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PropiedadNoEncontradaException.class)
    public String manejarPropiedadNoEncontrada(PropiedadNoEncontradaException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(PropiedadDuplicadaException.class)
    public String manejarPropiedadDuplicada(PropiedadDuplicadaException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "error";
    }
}
