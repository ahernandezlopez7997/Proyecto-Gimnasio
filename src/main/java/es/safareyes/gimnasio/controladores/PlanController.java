package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.PlanResponseDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.servicios.PlanService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/planes")
@AllArgsConstructor
public class PlanController {

    private PlanService service;

//    Lista de planes (ENDPOINT 6)
    @GetMapping()
    public List<PlanResponseDTO> consultarPlanes(@RequestParam(required = false) String nombre,
                                                 @RequestParam(required = false) Double precio) {
        return service.consultarPlanes(nombre, precio);
    }

}
