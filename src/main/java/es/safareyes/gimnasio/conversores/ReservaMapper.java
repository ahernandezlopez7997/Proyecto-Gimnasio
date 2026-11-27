package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.ReservaResponseDTO;
import es.safareyes.gimnasio.modelos.Actividad;
import es.safareyes.gimnasio.modelos.Reserva;
import es.safareyes.gimnasio.modelos.Socio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface ReservaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "socio", source = "socio")
    @Mapping(target = "actividad", source = "actividad")
    @Mapping(target = "fechaReserva", source = "fechaReserva")
    Reserva toEntity(Socio socio, Actividad actividad, LocalDateTime fechaReserva);

    @Mapping(source = "socio.id", target = "idSocio")
    @Mapping(source = "actividad.id", target = "idActividad")
    ReservaResponseDTO toDTO(Reserva reserva);
}
