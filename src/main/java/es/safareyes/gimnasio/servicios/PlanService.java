package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.PlanMapper;
import es.safareyes.gimnasio.dtos.PlanResponseDTO;
import es.safareyes.gimnasio.modelos.Plan;
import es.safareyes.gimnasio.repositorios.IPlanRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PlanService {

    private IPlanRepository repository;
    private PlanMapper mapper;

//    Nuevo metodo para hacer servicios con el mapper. (ENDPOINT 6)
    public List<PlanResponseDTO> consultarPlanes(String nombre, Double precio) {
        return mapper.toDTO(repository.BuscarPorNombreYPrecio(nombre, precio));
    }


}
