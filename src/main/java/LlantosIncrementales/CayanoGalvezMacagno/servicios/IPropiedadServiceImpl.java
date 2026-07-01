package LlantosIncrementales.CayanoGalvezMacagno.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import LlantosIncrementales.CayanoGalvezMacagno.accesoDatos.IPropiedadRepo;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.HistorialEstadoPropiedad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.Propiedad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.TipoPropiedad;
import LlantosIncrementales.CayanoGalvezMacagno.excepciones.PropiedadDuplicadaException;
import LlantosIncrementales.CayanoGalvezMacagno.excepciones.PropiedadNoEncontradaException;

@Service
public class IPropiedadServiceImpl implements IPropiedadService {

    @Autowired
    private IPropiedadRepo propiedadRepo;

    @Override
    @Transactional(readOnly = true)
    public List<Propiedad> listarTodas() {
        return propiedadRepo.findByEliminadaFalseOrderByCiudadAscDireccionAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Propiedad> buscarConFiltros(String direccion, String ciudad, TipoPropiedad tipo, EstadoDisponibilidad estado) {
        return propiedadRepo.buscarConFiltros(direccion, ciudad, tipo, estado);
    }

    @Override
    @Transactional(readOnly = true)
    public Propiedad buscarPorId(Long id) {
        return propiedadRepo.findByIdAndEliminadaFalse(id)
                .orElseThrow(() -> new PropiedadNoEncontradaException(id));
    }

    @Override
    @Transactional
    public Propiedad crear(Propiedad propiedad) {
        validarNoDuplicado(propiedad.getDireccion(), propiedad.getCiudad());
        if (propiedad.getEstadoDisponibilidad() == null) {
            propiedad.setEstadoDisponibilidad(EstadoDisponibilidad.DISPONIBLE);
        }
        propiedad.setEliminada(false);
        propiedad = propiedadRepo.save(propiedad);
        propiedad.getHistorialEstados().add(
                new HistorialEstadoPropiedad(propiedad.getEstadoDisponibilidad(), propiedad));
        return propiedadRepo.save(propiedad);
    }

    @Override
    @Transactional
    public Propiedad actualizar(Long id, Propiedad datos) {
        Propiedad propiedad = buscarPorId(id);

        boolean cambioDireccion = !propiedad.getDireccion().equalsIgnoreCase(datos.getDireccion());
        boolean cambioCiudad = !propiedad.getCiudad().equalsIgnoreCase(datos.getCiudad());
        if (cambioDireccion || cambioCiudad) {
            validarNoDuplicado(datos.getDireccion(), datos.getCiudad());
        }

        boolean cambioEstado = !propiedad.getEstadoDisponibilidad().equals(datos.getEstadoDisponibilidad());

        propiedad.setDireccion(datos.getDireccion());
        propiedad.setCiudad(datos.getCiudad());
        propiedad.setTipo(datos.getTipo());
        propiedad.setCantidadAmbientes(datos.getCantidadAmbientes());
        propiedad.setMetrosCuadrados(datos.getMetrosCuadrados());
        propiedad.setDescripcion(datos.getDescripcion());
        propiedad.setComodidades(datos.getComodidades());
        propiedad.setFotosUrls(datos.getFotosUrls());
        propiedad.setEstadoDisponibilidad(datos.getEstadoDisponibilidad());
        propiedad.setPropietario(datos.getPropietario());

        if (cambioEstado) {
            propiedad.getHistorialEstados().add(
                    new HistorialEstadoPropiedad(datos.getEstadoDisponibilidad(), propiedad));
        }

        return propiedadRepo.save(propiedad);
    }

    @Override
    @Transactional
    public void eliminarLogico(Long id) {
        Propiedad propiedad = buscarPorId(id);
        propiedad.setEliminada(true);
        propiedadRepo.save(propiedad);
    }

    private void validarNoDuplicado(String direccion, String ciudad) {
        if (propiedadRepo.existsByDireccionAndCiudadAndEliminadaFalse(direccion, ciudad)) {
            throw new PropiedadDuplicadaException(direccion, ciudad);
        }
    }
}
