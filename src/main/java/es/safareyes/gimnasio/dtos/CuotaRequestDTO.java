package es.safareyes.gimnasio.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CuotaRequestDTO(
        @NotNull
        @Positive
        Integer idCuota
) {
}
