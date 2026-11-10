package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.servicios.AccesoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accesos")
@AllArgsConstructor
public class AccesoController {

    private AccesoService service;


}
