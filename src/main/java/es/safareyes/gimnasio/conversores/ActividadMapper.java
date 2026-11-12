package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.ActividadResponseDTO;
import es.safareyes.gimnasio.modelos.Actividad;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ActividadMapper {

    @Mapping(target = "duracion", ignore = true)
    @Mapping(target = "monitor", ignore = true)
    Actividad toEntity(ActividadResponseDTO dto);

    @Mapping(target = "reservas", ignore = true)
    @Mapping(target = "plazasLibres", ignore = true)
    ActividadResponseDTO toDTO(Actividad entity);

    @Mapping(target = "reservas", ignore = true)
    @Mapping(target = "plazasLibres", source = "plazasLibres")
    ActividadResponseDTO toDTO(Actividad entity, Long plazasLibres);

    List<ActividadResponseDTO> toDTO(List<Actividad> entities);
    List<Actividad> toEntity(List<ActividadResponseDTO> dtos);
}
