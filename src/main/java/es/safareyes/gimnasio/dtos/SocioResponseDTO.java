package es.safareyes.gimnasio.dtos;

public record SocioResponseDTO(
        Integer id,
        String nombre,
        String apellidos,
        String dni,
        String fechaAlta,
        Integer telefono,
        String email,
        String matricula,
        Boolean estado
//        Tengo que traeme los datos del usuario
) {
}
