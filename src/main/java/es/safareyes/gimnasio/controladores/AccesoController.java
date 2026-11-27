package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.AccesoRequestDTO;
import es.safareyes.gimnasio.dtos.AccesoResponseDTO;
import es.safareyes.gimnasio.dtos.AccesoSalidaDTO;
import es.safareyes.gimnasio.dtos.AforoActualDTO;
import es.safareyes.gimnasio.servicios.AccesoServiceImpl;
import es.safareyes.gimnasio.servicios.IAccesoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accesos")
@AllArgsConstructor
public class AccesoController {

    private IAccesoService service;

    @GetMapping("/aforo")
    public AforoActualDTO consultarAforo() {
        return service.consultarAforo();
    }

    @PostMapping("/entrada")
    public AccesoResponseDTO registroEntrada(@Valid @RequestBody AccesoRequestDTO dto) {
        return service.registrarEntrada(dto);
    }

    @PostMapping("/salida")
    public AccesoSalidaDTO registrarSalida(@Valid @RequestBody AccesoRequestDTO dto) {
        return service.registrarSalida(dto);
    }

}
