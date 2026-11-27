package es.safareyes.gimnasio.dtos;

import java.time.LocalDateTime;

public record ReservaResponseDTO(
        Integer id,
        Integer idSocio,
        Integer idActividad,
        LocalDateTime fechaReserva
) {
}
