package LlantosIncrementales.CayanoGalvezMacagno.accesoDatos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Provincia;

public interface IProvinciaRepo extends JpaRepository<Provincia, Long> {
    List<Provincia> findAllByOrderByNombreAsc();
}
