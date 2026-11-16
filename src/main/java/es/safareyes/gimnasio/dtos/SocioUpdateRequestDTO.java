package es.safareyes.gimnasio.dtos;

import jakarta.validation.constraints.*;

public record SocioUpdateRequestDTO(

        @NotBlank(message = "email obligatorio")
        @Email(message = "Formato de email incorrecto")
        String email,

        @NotNull(message = "Telefono obligatorio")
        @Min(value = 100000000)
        @Max(value = 999999999)
        Integer telefono,

        @NotBlank(message = "Matricula obligatoria")
        @Pattern(regexp = "\\d{4}[BCDFGHJKLMNPQRSTVWXYZ]{3}",
                message = "Formato de matrícula: 2546BCD"
        )
        String matricula,

        @NotNull(message = "Plan obligatorio")
        Integer idPlan
) {
}
