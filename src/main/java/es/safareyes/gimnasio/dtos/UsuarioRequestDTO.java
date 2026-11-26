package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Rol;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDTO(
        String nombre,
        String apellidos,
        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no es válido")
        String email,
        String password,
        String confirmPassword
) {
}
