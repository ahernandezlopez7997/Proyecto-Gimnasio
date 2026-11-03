package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.validaciones.DniValido;
import jakarta.validation.constraints.*;

public record SocioRequestDTO(

        @NotBlank(message = "DNI obligatorio")
        @DniValido
        String dni,

        @NotNull(message = "Teléfono obligatorio")
        @Min(value = 100000000)
        @Max(value = 999999999)
        Integer telefono,

        @NotBlank(message = "Matrícula obligatoria")
        @Pattern(regexp = "\\d{4}[BCDFGHJKLMNPQRSTVWXYZ]{3}", message = "Formato de matrícula: 2546BCD")
        String matricula, // Hay que ver como autgenerarla
        @NotNull
        Boolean estado,

        @NotNull
        Integer idUsuario,

        @NotNull
        Integer idPlan
) {

}
