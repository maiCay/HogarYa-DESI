package LlantosIncrementales.CayanoGalvezMacagno.accesoDatos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Ciudad;

public interface ICiudadRepo extends JpaRepository<Ciudad, Long> {
    List<Ciudad> findAllByOrderByNombreAsc();
}
