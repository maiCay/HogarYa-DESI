package LlantosIncrementales.CayanoGalvezMacagno.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import LlantosIncrementales.CayanoGalvezMacagno.accesoDatos.IPersonaRepo;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.Persona;

@Service
public class IPersonaServiceImpl implements IPersonaService {

    @Autowired
    private IPersonaRepo personaRepo;

    @Override
    public List<Persona> listarPersonasActivas() {
        return personaRepo.findByEliminadaFalseOrderByApellidoAscNombreAsc();
    }

    @Override
    public Persona buscarPorId(Long id) {
        return personaRepo.findById(id).orElse(null);
    }
}
