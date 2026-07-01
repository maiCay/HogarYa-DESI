package LlantosIncrementales.CayanoGalvezMacagno.excepciones;

public class PropiedadNoEncontradaException extends RuntimeException {

    public PropiedadNoEncontradaException(Long id) {
        super("No se encontró la propiedad con ID: " + id);
    }
}
