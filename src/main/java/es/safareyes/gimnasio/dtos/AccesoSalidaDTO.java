package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Permiso;

import java.time.LocalDateTime;

public record AccesoSalidaDTO(
        Integer id,
        LocalDateTime fechaSalida,
        Integer idSocio
) {
}
