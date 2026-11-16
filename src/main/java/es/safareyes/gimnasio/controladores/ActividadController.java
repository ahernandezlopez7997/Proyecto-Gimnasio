package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.ActividadResponseDTO;
import es.safareyes.gimnasio.servicios.ActividadService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/actividades")
@AllArgsConstructor
public class ActividadController {

    private ActividadService service;

    @GetMapping
    public List<ActividadResponseDTO> actividadesDelDia(@RequestParam(required = false) LocalDate fecha) {
        return service.actividadesDelDia(fecha);
    }
}
