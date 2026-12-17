package es.safareyes.gimnasio.dtosIntegracion;

public record EstadoSocioResponse(
        String dni,
        boolean socioActivo,
        boolean cuotaAlCorriente,
        String plan
) {
}
