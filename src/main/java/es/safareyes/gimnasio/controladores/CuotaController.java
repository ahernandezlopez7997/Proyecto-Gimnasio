package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import es.safareyes.gimnasio.servicios.CuotaService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cuotas")
@AllArgsConstructor
public class CuotaController {

//    Puedes ponerle o autowired o un contructor, aqui uso @AllArgsConstructor de lombok para que genere el constructor con todos los atributos
    private CuotaService service;


}
