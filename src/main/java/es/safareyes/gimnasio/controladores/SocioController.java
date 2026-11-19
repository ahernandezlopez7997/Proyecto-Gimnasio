package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.dtos.SocioRequestDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.dtos.SocioUpdateRequestDTO;
import es.safareyes.gimnasio.servicios.SocioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/socios")
@AllArgsConstructor
public class SocioController {

    private SocioService service;

    //    Dar de alta a un socio (ENDPOINT 1)
    @PostMapping
    public void altaSocio(@Valid @RequestBody SocioRequestDTO dto) {
        service.altaSocio(dto);
    }

    //    Listado con filtros (ENDPOINT 2)
    @GetMapping("/filtro")
    public List<SocioResponseDTO> consultarSocio(@RequestParam(required = false) String dni,
                                                 @RequestParam(required = false) String matricula) {
        return service.consultarSocio(dni, matricula);
    }

    //    Ficha del socio con su plan (ENDPOINT 3)
    @GetMapping("/{id}")
    public SocioResponseDTO fichaSocio(@PathVariable Integer id) {
        return service.fichaSocio(id);
    }

    //    Modificar un socio (ENDPOINT 4)
    @PutMapping("/{id}")
    public void modificarSocio(@PathVariable Integer id, @Valid @RequestBody SocioUpdateRequestDTO dto) {
        service.modificarSocio(id, dto);
    }

//    Borrado fisico
//    @DeleteMapping("/{id}")
//    public void eliminarSocioFisico(@PathVariable Integer id) {
//        service.eliminarSocioFisico(id);
//    }

//    Borrado logico (ENDPOINT 5)
//    Alternar estado de socio? Un socio inactivo que pague atrasos sigue sin poder entrar

    @PatchMapping("/{id}")
    public Map<String, String> eliminarSocio(@PathVariable Integer id) {
        service.eliminarSocio(id);
//        Mandamos un json para que se sepa que el cambio de estado se ha realizado.
        return Map.of("mensaje", "Cambio de estado del socio realizado.");
    }


//    Metodo sin acabar para listado de historial paginado de cuotas
    @GetMapping("/{id}/cuotas") // Poner entreparentesis los adicionales de la API, por ejemplo: /listaCuotas
    public Page<CuotaResponseDTO> consultarCuotas(
            @PathVariable Integer id, @PageableDefault(size = 10) Pageable pageable) {
        return service.consultarCuotas(id, pageable);
    }

}
