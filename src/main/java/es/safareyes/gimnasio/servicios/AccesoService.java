package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.dtos.AccesoResponseDTO;
import es.safareyes.gimnasio.dtos.AforoActualDTO;
import es.safareyes.gimnasio.modelos.Permiso;
import es.safareyes.gimnasio.repositorios.IAccesoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccesoService {

    private IAccesoRepository repository;

    public AforoActualDTO consultarAforo() {
        Integer accesosPermitidos = Math.toIntExact(
                repository.contarAccesosPermitidos(Permiso.PERMITIDO)
        );

        return new AforoActualDTO(accesosPermitidos, 150);
    }
}
