package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.conversores.AccesoMapper;
import es.safareyes.gimnasio.dtos.AccesoResponseDTO;
import es.safareyes.gimnasio.dtos.AforoActualDTO;
import es.safareyes.gimnasio.servicios.AccesoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accesos")
@AllArgsConstructor
public class AccesoController {

    private AccesoService service;

    @GetMapping("/aforo")
    public AforoActualDTO consultarAforo() {
        return service.consultarAforo();
    }
}
