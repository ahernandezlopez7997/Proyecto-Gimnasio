package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.SocioRequestDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.dtos.SocioUpdateRequestDTO;
import es.safareyes.gimnasio.modelos.Socio;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SocioMapper {

//    Convierte el DTO de alta en una entidad Socio.
//    Las relaciones se cargarán en el servicio usando sus IDs.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaAlta", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "plan", ignore = true)
//    En caso de autogenerar la matricula, añadirlo tambien aqui.
    Socio toEntity(SocioRequestDTO dto);


//    Convierte el DTO en una entidad Socio.
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "plan", ignore = true)
    Socio toEntity(SocioResponseDTO dto);


    /**
     * Esto es para mapear los campos de la entidad Socio a los campos del DTO SocioResponseDTO,
     * incluyendo los campos del objeto Usuario que está relacionado con Socio.
     */
    @Mapping(source = "usuario.nombre", target = "nombre")
    @Mapping(source = "usuario.apellidos", target = "apellidos")
    @Mapping(source = "usuario.email", target = "email")
    @Mapping(source = "plan.nombre", target = "plan")
    SocioResponseDTO toDTO(Socio entity);


    /**
     * convierte una lista de entidades a una lista de DTOs.
     * Por eso el servicio puede pasarle findAll() directamente.
     */
    List<Socio> toEntity(List<SocioResponseDTO> dtos);
    List<SocioResponseDTO> toDTO(List<Socio> entities);

//    Copia los datos del DTO de actualización en la entidad Socio.
    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "telefono", target = "telefono")
    @Mapping(source = "matricula", target = "matricula")
    void actualizarDatos(SocioUpdateRequestDTO dto, @MappingTarget Socio socio);
}
