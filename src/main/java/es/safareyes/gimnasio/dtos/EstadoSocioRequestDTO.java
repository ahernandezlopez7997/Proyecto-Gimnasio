package es.safareyes.gimnasio.dtos;

import jakarta.validation.constraints.NotNull;

public record EstadoSocioRequestDTO(
        @NotNull(message = "El estado es obligatorio")
        Boolean estado
) {
}
