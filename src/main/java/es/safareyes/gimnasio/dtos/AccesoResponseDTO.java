package es.safareyes.gimnasio.dtos;

import es.safareyes.gimnasio.modelos.Acceso;

import java.time.LocalDateTime;

public record AccesoResponseDTO(
        Integer id,
        LocalDateTime fechaAcceso,
        LocalDateTime fechaSalida,
        Integer aforo,
        Boolean permiso,
//        Tengo que pensar como enviar los motivos de negar el paso por el torno
//        String motivoNegacion
        Integer idSocio
) {

//    Metodo para convertir un objeto Acceso en un objeto AccesoResponseDTO
    public static AccesoResponseDTO of(Acceso acceso) {
        return new AccesoResponseDTO(
                acceso.getId(),
                acceso.getFechaAcceso(),
                acceso.getFechaSalida(),
                acceso.getAforo(),
                acceso.getPermiso(),
                acceso.getSocio().getId()
        );
    }
}
