package es.safareyes.gimnasio.client.mock;

import es.safareyes.gimnasio.dtosIntegracion.BonificacionResponse;
import es.safareyes.gimnasio.dtosIntegracion.CrearBonificacionRequest;
import es.safareyes.gimnasio.excepciones.RecursoNoEncontradoException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/integracion")
@Profile("mock")
@Slf4j
public class ParkControlSimulador {

    @PostMapping("/bonificaciones")
    public BonificacionResponse aplicar(@RequestBody CrearBonificacionRequest peticion)
            throws InterruptedException {
        String matricula = peticion.matricula();
        log.info("SIMULADOR ParkControl · bonificación para {}", matricula);

        if (matricula.startsWith("9")) {
            Thread.sleep(5000); // timeout
        }
        if (matricula.startsWith("0")) {
            throw new RecursoNoEncontradoException("Sin ticket activo");
        }
        if (matricula.startsWith("5")) {
            throw new IllegalStateException("Fallo simulado");
        }
        return new BonificacionResponse(
                matricula, 842L, "GIMNASIO", 60, new BigDecimal("1.35"));
    }
}
