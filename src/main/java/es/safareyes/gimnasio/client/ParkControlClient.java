package es.safareyes.gimnasio.client;

import es.safareyes.gimnasio.dtosIntegracion.BonificacionResponse;
import es.safareyes.gimnasio.dtosIntegracion.CrearBonificacionRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "parkcontrol"
        , url = "${safareyes.parkcontrol.url}"
        , configuration = ClienteintegracionConfig.class)
public interface ParkControlClient {

    @PostMapping("/api/v1/integracion/bonificaciones")
    BonificacionResponse aplicar(@RequestBody CrearBonificacionRequest peticion);
}
