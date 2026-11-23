package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Rol;

public record UsuarioRequestDTO(
        String nombre,
        String apellidos,
        String email,
        String password,
        String confirmPassword
) {
}
