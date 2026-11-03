package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.SocioMapper;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.repositorios.ISocioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class SocioService {

    private ISocioRepository repository;
    private SocioMapper mapper;

//    Consultamos todos los socios de la base de datos y lo conviertimos a DTOs para devolverlos al controlador.
    public List<SocioResponseDTO> consultarSocios() {
        return mapper.toDTO(repository.findAll());
    }

}
