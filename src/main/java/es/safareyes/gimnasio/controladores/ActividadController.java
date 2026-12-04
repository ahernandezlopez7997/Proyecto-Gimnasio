package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.ActividadResponseDTO;
import es.safareyes.gimnasio.dtos.ReservaResponseDTO;
import es.safareyes.gimnasio.modelos.Usuario;
import es.safareyes.gimnasio.servicios.ActividadService;
import es.safareyes.gimnasio.servicios.ReservaService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/actividades")
@AllArgsConstructor
public class ActividadController {

    private ActividadService service;
    private ReservaService reservaService;

    @GetMapping
    public List<ActividadResponseDTO> actividadesDelDia(@RequestParam(required = false) LocalDate fecha) {
        return service.actividadesDelDia(fecha);
    }

    @PostMapping("/{id}/reservas")
    public ReservaResponseDTO reservar(@PathVariable Integer id,
                                       @AuthenticationPrincipal Usuario usuario) {
        return reservaService.reservar(id, usuario.getId());
    }


}
