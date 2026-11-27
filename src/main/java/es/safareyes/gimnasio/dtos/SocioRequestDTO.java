package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.validaciones.DniValido;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record SocioRequestDTO(

        @NotBlank(message = "DNI obligatorio")
        @DniValido
        String dni,

        @NotNull(message = "Teléfono obligatorio")
        @Min(value = 100000000)
        @Max(value = 999999999)
        Integer telefono,

        @Pattern(regexp = "\\d{4}[BCDFGHJKLMNPRSTVWXYZ]{3}", message = "Formato de matrícula: 2546BCD")
        String matricula,
        @NotNull
        Boolean estado,

        @NotNull
        @Valid
        UsuarioRequestDTO usuario,

        @NotNull
        Integer idPlan
) {

}
