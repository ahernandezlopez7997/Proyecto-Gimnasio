package es.safareyes.gimnasio.dtosIntegracion;

import java.math.BigDecimal;

public record BonificacionResponse(
        String matricula,
        Long ticketId,
        String promocion,
        int minutosAplicados,
        BigDecimal importeActual
) {
}
