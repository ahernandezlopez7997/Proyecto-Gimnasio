package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.dtos.EstadoSocioRequestDTO;
import es.safareyes.gimnasio.dtos.ReservaResponseDTO;
import es.safareyes.gimnasio.dtos.SocioRequestDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.dtos.SocioUpdateRequestDTO;
import es.safareyes.gimnasio.modelos.Usuario;
import es.safareyes.gimnasio.servicios.ReservaService;
import es.safareyes.gimnasio.servicios.SocioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/socios")
@AllArgsConstructor
public class SocioController {

    private SocioService service;
    private ReservaService reservaService;

    @GetMapping("/me")
    public SocioResponseDTO fichaPropia(@AuthenticationPrincipal Usuario usuario) {
        return service.fichaPropia(usuario.getId());
    }

    @GetMapping("/me/cuotas")
    public Page<CuotaResponseDTO> consultarCuotasPropias(
            @AuthenticationPrincipal Usuario usuario, @PageableDefault(size = 10) Pageable pageable) {
        return service.consultarCuotasPropias(usuario.getId(), pageable);
    }

    @GetMapping("/me/reservas")
    public Page<ReservaResponseDTO> consultarReservasPropias(
            @AuthenticationPrincipal Usuario usuario, @PageableDefault(size = 10) Pageable pageable) {
        return reservaService.consultarReservasPropias(usuario.getId(), pageable);
    }

    //    Dar de alta a un socio (ENDPOINT 1)
    @PostMapping
    public void altaSocio(@Valid @RequestBody SocioRequestDTO dto) {
        service.altaSocio(dto);
    }

    //    Listado con filtros (ENDPOINT 2)
    @GetMapping("/filtro")
    public Page<SocioResponseDTO> consultarSocio(
            @RequestParam(required = false) String dni,
            @RequestParam(required = false) String matricula,
            @RequestParam(required = false) Boolean estado,
            @RequestParam(required = false) Integer idPlan,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaAlta,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return service.consultarSocio(dni, matricula, estado, idPlan, nombre, fechaAlta, pageable);
    }

    //    Ficha del socio con su plan (ENDPOINT 3)
    @GetMapping("/{id}")
//    el #p hace referencia al parametro, por ejemplo #p0 aqui hace referencia al Integer id
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCION') or (hasRole('SOCIO') and @socioService.esPropio(#p0, authentication))")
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

    @PatchMapping("/{id}/estado")
    public Map<String, String> cambiarEstadoSocio(@PathVariable Integer id, @Valid @RequestBody EstadoSocioRequestDTO dto) {
        service.cambiarEstadoSocio(id, dto.estado());
        return Map.of("mensaje", "Estado del socio actualizado.");
    }


//    Metodo sin acabar para listado de historial paginado de cuotas
    @GetMapping("/{id}/cuotas")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCION') or (hasRole('SOCIO') and @socioService.esPropio(#p0, authentication))")
    public Page<CuotaResponseDTO> consultarCuotas(
            @PathVariable Integer id, @PageableDefault(size = 10) Pageable pageable) {
        return service.consultarCuotas(id, pageable);
    }

}
