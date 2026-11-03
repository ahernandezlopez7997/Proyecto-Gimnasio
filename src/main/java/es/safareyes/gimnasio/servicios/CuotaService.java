package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import es.safareyes.gimnasio.repositorios.ICuotaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CuotaService {

    private ICuotaRepository repository;

}
