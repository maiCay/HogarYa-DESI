package LlantosIncrementales.CayanoGalvezMacagno.servicios;

import java.util.List;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Propiedad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.TipoPropiedad;

public interface IPropiedadService {

    List<Propiedad> listarTodas();

    List<Propiedad> buscarConFiltros(String direccion, String ciudad, TipoPropiedad tipo, EstadoDisponibilidad estado);

    Propiedad buscarPorId(Long id);

    Propiedad crear(Propiedad propiedad);

    Propiedad actualizar(Long id, Propiedad propiedad);

    void eliminarLogico(Long id);
}
