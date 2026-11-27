package es.safareyes.gimnasio.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record GeneradorCuotasRequestDTO(
        @NotNull
        @Min(1)
        @Max(12)
        Integer mes,

        @NotNull
        @Min(1900)
        Integer anio
) {
}
