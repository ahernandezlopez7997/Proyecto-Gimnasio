package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Permiso;

import java.time.LocalDateTime;

public record AccesoResponseDTO(
        Integer id,
        LocalDateTime fechaAcceso,
        LocalDateTime fechaSalida,
        Integer aforo,
        Permiso permiso,
        Integer idSocio
) {
}
