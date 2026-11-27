package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Rol;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDTO(
        String nombre,
        String apellidos,
        @NotBlank(message = "El nombre de usuario es obligatorio")
        String username,
        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no es válido")
        String email,
        Rol rol,
        @NotBlank(message = "La contraseña es obligatoria")
        String password,
        @NotBlank(message = "La confirmación de contraseña es obligatoria")
        String confirmPassword
) {
}
