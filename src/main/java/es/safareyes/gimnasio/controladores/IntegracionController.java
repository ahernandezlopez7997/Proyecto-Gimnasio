package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtosIntegracion.EstadoSocioResponse;
import es.safareyes.gimnasio.servicios.SocioIntegracionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/integracion")
@AllArgsConstructor
public class IntegracionController {

    private final SocioIntegracionService sociointegracionService;

    @GetMapping("/socios/{dni}/estado")
    public EstadoSocioResponse estado (@PathVariable("dni") String dni) {
        return sociointegracionService.consultarEstado(dni);
    }

}
