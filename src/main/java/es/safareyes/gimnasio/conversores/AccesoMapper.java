package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.AccesoResponseDTO;
import es.safareyes.gimnasio.dtos.AccesoSalidaDTO;
import es.safareyes.gimnasio.modelos.Acceso;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AccesoMapper {

    @Mapping(target = "socio", ignore = true)
    Acceso toEntity(AccesoResponseDTO dto);

//    Copia el id de la relacion al campo idSocio
    @Mapping(source = "socio.id", target = "idSocio")
    AccesoResponseDTO toDTO(Acceso entity);

    @Mapping(source = "socio.id", target = "idSocio")
    AccesoSalidaDTO toSalidaDTO(Acceso entity);

    List<AccesoResponseDTO> toDTO(List<Acceso> entities);
    List<Acceso> toEntity(List<AccesoResponseDTO> dtos);


}
