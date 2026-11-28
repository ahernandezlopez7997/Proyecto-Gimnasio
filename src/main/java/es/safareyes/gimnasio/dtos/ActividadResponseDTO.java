package es.safareyes.gimnasio.dtos;

import java.time.LocalDateTime;

public record ActividadResponseDTO(
        Integer id,
        String nombre,
        LocalDateTime fechaHora,
        Integer sala,
        Integer plazas,
        Integer reservas,
        Integer plazasLibres
) {
}
