package es.safareyes.gimnasio.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SocioRequestDTO(
//        Tengo que hacerle el validador personalizado
        String dni,

        @NotBlank(message = "Telefono obligatorio")
        @Pattern(regexp = "\\d{9}", message = "Formato de teléfono: 612345678")
        Integer telefono,
        @NotBlank(message = "Matrícula obligatoria")
        @Pattern(regexp = "\\d{4}[BCDFGHJKLMNPQRSTVWXYZ]{3}", message = "Formato de matrícula: 2546BCD")
        String matricula,
        Boolean estado,
        Integer idUsuario,
        Integer idPlan
) {

}
