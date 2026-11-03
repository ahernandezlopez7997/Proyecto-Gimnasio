package es.safareyes.gimnasio.dtos;

import jakarta.validation.constraints.*;

public record SocioRequestDTO(
//        Tengo que hacerle el validador personalizado

        String dni,

        @NotNull(message = "Teléfono obligatorio")
        @Min(value = 100000000)
        @Max(value = 999999999)
        Integer telefono,

        @NotBlank(message = "Matrícula obligatoria")
        @Pattern(regexp = "\\d{4}[BCDFGHJKLMNPQRSTVWXYZ]{3}", message = "Formato de matrícula: 2546BCD")
        String matricula,
        @NotNull
        Boolean estado,

        @NotNull
        Integer idUsuario,

        @NotNull
        Integer idPlan
) {

}
