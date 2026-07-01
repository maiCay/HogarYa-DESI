package LlantosIncrementales.CayanoGalvezMacagno.accesoDatos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Persona;

public interface IPersonaRepo extends JpaRepository<Persona, Long> {
    List<Persona> findByEliminadaFalseOrderByApellidoAscNombreAsc();
}
