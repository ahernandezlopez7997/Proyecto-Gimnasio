package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.dtos.IngresosMensualesDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import es.safareyes.gimnasio.servicios.CuotaService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuotas")
@AllArgsConstructor
public class CuotaController {

    private CuotaService service;

//    Consulta morosos (ENDPOINT 10)
    @GetMapping("/pendientes")
    public List<CuotaResponseDTO> consultarMorosos(
            @RequestParam Integer mes,
            @RequestParam Integer anio) {
        return service.consultarMorosos(mes, anio);
    }

//    Informes de los ingresos (ENDPOINT 16)
    @GetMapping("/informes/ingresos")
    public List<IngresosMensualesDTO> consultarIngresos(@RequestParam Integer anio) {
        return service.consultarIngresos(anio);
    }

//    Generación de cuotas mensuales (ENDPOINT 7)
    @PostMapping("/generar")
    public void generarCuotasMensuales(@RequestParam Integer mes,
                                       @RequestParam Integer anio) {
        service.generarCuotasMensuales(mes, anio);
    }
}
