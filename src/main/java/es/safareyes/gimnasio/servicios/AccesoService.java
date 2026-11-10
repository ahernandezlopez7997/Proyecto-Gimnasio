package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.repositorios.IAccesoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccesoService {

    private IAccesoRepository repository;

}
