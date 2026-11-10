package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Acceso;
import es.safareyes.gimnasio.modelos.Permiso;

import java.time.LocalDateTime;

public record AccesoResponseDTO(
        Integer id,
        LocalDateTime fechaAcceso,
        LocalDateTime fechaSalida,
        Integer aforo,
//        Permiso permiso,
        Integer idSocio
) {

//    Metodo para convertir un objeto Acceso en un objeto AccesoResponseDTO
    public static AccesoResponseDTO of(Acceso acceso) {
        return new AccesoResponseDTO(
                acceso.getId(),
                acceso.getFechaAcceso(),
                acceso.getFechaSalida(),
                acceso.getAforo(),
//                acceso.getPermiso(),
                acceso.getSocio().getId()
        );
    }
}
