package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.SocioRequestDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.modelos.Socio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SocioMapper {

//    Convierte el DTO de alta en una entidad Socio.
//    Las relaciones se cargarán en el servicio usando sus IDs.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaAlta", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "plan", ignore = true)
//    En caso de autogenerar la matricula, añadirlo tambien.
    Socio toEntity(SocioRequestDTO dto);


//    Convierte el DTO en una entidad Socio.
    Socio toEntity(SocioResponseDTO dto);


    /**
     * Esto es para mapear los campos de la entidad Socio a los campos del DTO SocioResponseDTO,
     * incluyendo los campos del objeto Usuario que está relacionado con Socio.
     */
    @Mapping(source = "usuario.nombre", target = "nombre")
    @Mapping(source = "usuario.apellidos", target = "apellidos")
    @Mapping(source = "usuario.email", target = "email")
    SocioResponseDTO toDTO(Socio entity);


    /**
     * convierte una lista de entidades a una lista de DTOs.
     * Por eso el servicio puede pasarle findAll() directamente.
     */
    List<Socio> toEntity(List<SocioResponseDTO> dto);
    List<SocioResponseDTO> toDTO(List<Socio> entity);
}
