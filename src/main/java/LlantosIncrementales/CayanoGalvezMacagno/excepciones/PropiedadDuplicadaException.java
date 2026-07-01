package LlantosIncrementales.CayanoGalvezMacagno.excepciones;

public class PropiedadDuplicadaException extends RuntimeException {

    public PropiedadDuplicadaException(String direccion, String ciudad) {
        super("Ya existe una propiedad activa con la dirección '" + direccion + "' en " + ciudad);
    }
}
