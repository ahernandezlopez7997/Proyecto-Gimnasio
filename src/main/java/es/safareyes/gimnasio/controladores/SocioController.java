package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.conversores.SocioMapper;
import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.servicios.SocioService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/socios")
@AllArgsConstructor
public class SocioController {

    private SocioService service;
    private SocioMapper mapper;

    @GetMapping
    public List<SocioResponseDTO> consultarSocios() {
        return service.consultarSocios();
    }

//    @PostMapping
//    public SocioResponseDTO altaSocio(SocioResponseDTO socio) {
//        return mapper.toDTO(service.altaSocio(mapper.toEntity(socio)));
//    }

//    Metodo sin acabar para listado de historial paginado de cuotas
//    @GetMapping("/{id}/cuotas") // Poner entreparentesis los adicionales de la API, por ejemplo: /listaCuotas
//    public List<CuotaResponseDTO> consultarCuotas() {
//        return service.consultarCuotas();
//    }

}
