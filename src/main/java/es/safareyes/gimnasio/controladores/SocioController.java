package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.conversores.SocioMapper;
import es.safareyes.gimnasio.dtos.SocioRequestDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.dtos.SocioUpdateRequestDTO;
import es.safareyes.gimnasio.servicios.SocioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void altaSocio(@Valid @RequestBody SocioRequestDTO json) {
        service.altaSocio(json);
    }

    @GetMapping("/filtro")
    public List<SocioResponseDTO> consultarSocio(@RequestParam(required = false) String dni,
                                                 @RequestParam(required = false) String matricula) {
        return service.consultarSocio(dni, matricula);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void modificarSocio(@PathVariable Integer id, @Valid @RequestBody SocioUpdateRequestDTO json) {
        service.modificarSocio(id, json);
    }

//    Cuidado al borrar un usuario.
    @DeleteMapping("/{id}")
    public void eliminarSocio(@PathVariable Integer id) {
        service.eliminarSocio(id);
    }

//    Metodo sin acabar para listado de historial paginado de cuotas
//    @GetMapping("/{id}/cuotas") // Poner entreparentesis los adicionales de la API, por ejemplo: /listaCuotas
//    public List<CuotaResponseDTO> consultarCuotas() {
//        return service.consultarCuotas();
//    }

}
