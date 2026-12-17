package es.safareyes.gimnasio.dtosIntegracion;

public record CrearBonificacionRequest(
        String matricula,
        String origen,
        String referencia
) {
}
