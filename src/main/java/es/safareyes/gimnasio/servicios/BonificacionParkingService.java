package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.client.IntegracionNoDisponibleException;
import es.safareyes.gimnasio.client.IntegracionRechazadaException;
import es.safareyes.gimnasio.client.ParkControlClient;
import es.safareyes.gimnasio.dtosIntegracion.BonificacionResponse;
import es.safareyes.gimnasio.dtosIntegracion.CrearBonificacionRequest;
import es.safareyes.gimnasio.dtosIntegracion.ResultadoIntegracion;
import es.safareyes.gimnasio.modelos.Socio;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BonificacionParkingService {

    public static final String SERVICIO = "PARKCONTROL";

    private final ParkControlClient parkControlClient;

    public ResultadoIntegracion bonificar(Socio socio, Long accesoId) {
        // 1 · Si el socio no tiene matrícula, NO llames a nadie: noAplica(...)
        String matricula = socio.getMatricula();
        if (matricula == null || matricula.isBlank()) {
            return ResultadoIntegracion.noAplica(SERVICIO, "El socio no tiene matrícula");
        }

        try {
            // 2 · Monta la petición: matrícula del socio, origen "FITZONE" y
            // referencia "ACC-" + el id del acceso. Llama y lee la respuesta.
            CrearBonificacionRequest peticion = new CrearBonificacionRequest(
                    matricula.trim(),
                    "FITZONE",
                    "ACC-" + accesoId
            );
            BonificacionResponse respuesta = parkControlClient.aplicar(peticion);

            // 3 · Devuelve ok(...) contando los minutos que te han aplicado.
            int minutos = respuesta.minutosAplicados();
            return ResultadoIntegracion.ok(
                    SERVICIO,
                    "Se han aplicado " + minutos + " minutos de bonificación",
                    minutos > 0
            );
        } catch (IntegracionRechazadaException e) {
            // 4 · Lo normal: no tiene ticket activo (404) o ya se le aplicó (409).
            log.warn("Integración {} rechazada: {}", SERVICIO, e.getMessage());
            return ResultadoIntegracion.rechazado(SERVICIO, e.getMessage());
        } catch (IntegracionNoDisponibleException | FeignException e) {
            // 5 · El aparcamiento no responde. log.error y noDisponible(...).
            log.error("Integración {} no disponible", SERVICIO, e);
            return ResultadoIntegracion.noDisponible(SERVICIO, e.getMessage());
        }
    }
}
