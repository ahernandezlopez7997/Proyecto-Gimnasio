package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Permiso;
import es.safareyes.gimnasio.validaciones.DniValido;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AccesoRequestDTO(
        @NotBlank
        @DniValido
        String dni

) {
}
