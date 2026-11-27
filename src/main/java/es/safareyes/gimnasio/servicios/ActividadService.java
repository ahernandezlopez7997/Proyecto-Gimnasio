package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.dtos.ActividadResponseDTO;
import es.safareyes.gimnasio.repositorios.IActividadRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ActividadService {

    private IActividadRepository repository;

//    Metodo para obtener las actividades del dia con plazas libres
    public List<ActividadResponseDTO> actividadesDelDia(LocalDate fecha) {
        if (fecha == null) {
            fecha = LocalDate.now();
        }
//        Convertimos LocalDateTime a fecha
        LocalDateTime inicio = fecha.atStartOfDay();
//        Controlamos que solo se pasen las actividades del dia actual
        LocalDateTime fin = fecha.plusDays(1).atStartOfDay();
        return repository.actividadesConPlazasLibres(inicio, fin);
    }

}
