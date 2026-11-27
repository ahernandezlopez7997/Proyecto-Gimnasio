package es.safareyes.gimnasio.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ReservaRequestDTO(
//        Este campo es provisional hasta que se añada la seguridad
        @NotNull(message = "El id del socio es obligatorio")
        @Positive(message = "El id del socio debe ser positivo")
        Integer idSocio
) {
}
