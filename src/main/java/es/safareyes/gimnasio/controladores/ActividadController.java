package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.ActividadResponseDTO;
import es.safareyes.gimnasio.dtos.ReservaRequestDTO;
import es.safareyes.gimnasio.dtos.ReservaResponseDTO;
import es.safareyes.gimnasio.servicios.ActividadService;
import es.safareyes.gimnasio.servicios.ReservaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("@socioService.esPropio(#p1.idSocio(), authentication)")
    public ReservaResponseDTO reservar(@PathVariable Integer id,
                                       @Valid @RequestBody ReservaRequestDTO dto){
        return reservaService.reservar(id, dto);
    }


}
