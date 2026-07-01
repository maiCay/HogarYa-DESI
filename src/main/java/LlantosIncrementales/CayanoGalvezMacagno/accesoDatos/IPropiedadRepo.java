package LlantosIncrementales.CayanoGalvezMacagno.accesoDatos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Propiedad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.TipoPropiedad;

public interface IPropiedadRepo extends JpaRepository<Propiedad, Long> {

    List<Propiedad> findByEliminadaFalseOrderByCiudadAscDireccionAsc();

    Optional<Propiedad> findByIdAndEliminadaFalse(Long id);

    List<Propiedad> findByEliminadaFalseAndCiudadContainingIgnoreCase(String ciudad);

    @Query("SELECT p FROM Propiedad p WHERE p.eliminada = false AND "
         + "(:direccion IS NULL OR LOWER(p.direccion) LIKE LOWER(CONCAT('%', :direccion, '%'))) AND "
         + "(:ciudad IS NULL OR LOWER(p.ciudad) LIKE LOWER(CONCAT('%', :ciudad, '%'))) AND "
         + "(:tipo IS NULL OR p.tipo = :tipo) AND "
         + "(:estado IS NULL OR p.estadoDisponibilidad = :estado)")
    List<Propiedad> buscarConFiltros(@Param("direccion") String direccion,
                                     @Param("ciudad") String ciudad,
                                     @Param("tipo") TipoPropiedad tipo,
                                     @Param("estado") EstadoDisponibilidad estado);

    boolean existsByDireccionAndCiudadAndEliminadaFalse(String direccion, String ciudad);
}
