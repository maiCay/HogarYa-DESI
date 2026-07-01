package LlantosIncrementales.CayanoGalvezMacagno.servicios;

import java.util.List;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Persona;

public interface IPersonaService {
    List<Persona> listarPersonasActivas();
    Persona buscarPorId(Long id);
}
