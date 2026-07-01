package LlantosIncrementales.CayanoGalvezMacagno;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import LlantosIncrementales.CayanoGalvezMacagno.accesoDatos.IPropiedadRepo;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.Persona;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.Propiedad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.TipoPropiedad;
import LlantosIncrementales.CayanoGalvezMacagno.excepciones.PropiedadDuplicadaException;
import LlantosIncrementales.CayanoGalvezMacagno.excepciones.PropiedadNoEncontradaException;
import LlantosIncrementales.CayanoGalvezMacagno.servicios.IPropiedadServiceImpl;

@ExtendWith(MockitoExtension.class)
class PropiedadServiceTest {

    @Mock
    private IPropiedadRepo propiedadRepo;

    @InjectMocks
    private IPropiedadServiceImpl propiedadService;

    private Persona propietario;
    private Propiedad propiedad;

    @BeforeEach
    void setUp() {
        propietario = new Persona();
        propietario.setId(1L);
        propietario.setNombre("Juan");
        propietario.setApellido("Perez");

        propiedad = new Propiedad();
        propiedad.setDireccion("Av. Siempre Viva 123");
        propiedad.setCiudad("Cordoba");
        propiedad.setTipo(TipoPropiedad.CASA);
        propiedad.setCantidadAmbientes(3);
        propiedad.setMetrosCuadrados(120.0);
        propiedad.setEstadoDisponibilidad(EstadoDisponibilidad.DISPONIBLE);
        propiedad.setPropietario(propietario);
        propiedad.setEliminada(false);
    }

    @Test
    void testListarTodas() {
        when(propiedadRepo.findByEliminadaFalseOrderByCiudadAscDireccionAsc())
                .thenReturn(List.of(propiedad));

        List<Propiedad> resultado = propiedadService.listarTodas();

        assertEquals(1, resultado.size());
        verify(propiedadRepo).findByEliminadaFalseOrderByCiudadAscDireccionAsc();
    }

    @Test
    void testBuscarPorId_Existente() {
        when(propiedadRepo.findByIdAndEliminadaFalse(1L))
                .thenReturn(Optional.of(propiedad));

        Propiedad resultado = propiedadService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals("Av. Siempre Viva 123", resultado.getDireccion());
    }

    @Test
    void testBuscarPorId_NoExistente() {
        when(propiedadRepo.findByIdAndEliminadaFalse(999L))
                .thenReturn(Optional.empty());

        assertThrows(PropiedadNoEncontradaException.class,
                () -> propiedadService.buscarPorId(999L));
    }

    @Test
    void testCrear_PropiedadDuplicada() {
        when(propiedadRepo.existsByDireccionAndCiudadAndEliminadaFalse(
                "Av. Siempre Viva 123", "Cordoba")).thenReturn(true);

        assertThrows(PropiedadDuplicadaException.class,
                () -> propiedadService.crear(propiedad));
    }

    @Test
    void testCrear_Exitoso() {
        when(propiedadRepo.existsByDireccionAndCiudadAndEliminadaFalse(anyString(), anyString()))
                .thenReturn(false);
        when(propiedadRepo.save(any(Propiedad.class))).thenReturn(propiedad);

        Propiedad resultado = propiedadService.crear(propiedad);

        assertNotNull(resultado);
        assertEquals(EstadoDisponibilidad.DISPONIBLE, resultado.getEstadoDisponibilidad());
        verify(propiedadRepo, times(2)).save(any(Propiedad.class));
    }

    @Test
    void testEliminarLogico() {
        when(propiedadRepo.findByIdAndEliminadaFalse(1L))
                .thenReturn(Optional.of(propiedad));
        when(propiedadRepo.save(any(Propiedad.class))).thenReturn(propiedad);

        propiedadService.eliminarLogico(1L);

        assertTrue(propiedad.isEliminada());
        verify(propiedadRepo).save(propiedad);
    }

    @Test
    void testActualizar_CambioDireccionDuplicado() {
        Propiedad existente = new Propiedad();
        existente.setDireccion("Otra Direccion 456");
        existente.setCiudad("Cordoba");
        existente.setEstadoDisponibilidad(EstadoDisponibilidad.DISPONIBLE);

        when(propiedadRepo.findByIdAndEliminadaFalse(1L))
                .thenReturn(Optional.of(existente));
        when(propiedadRepo.existsByDireccionAndCiudadAndEliminadaFalse(
                "Av. Siempre Viva 123", "Cordoba")).thenReturn(true);

        Propiedad datos = new Propiedad();
        datos.setDireccion("Av. Siempre Viva 123");
        datos.setCiudad("Cordoba");
        datos.setEstadoDisponibilidad(EstadoDisponibilidad.DISPONIBLE);

        assertThrows(PropiedadDuplicadaException.class,
                () -> propiedadService.actualizar(1L, datos));
    }
}
