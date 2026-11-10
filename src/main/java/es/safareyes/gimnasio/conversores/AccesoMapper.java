package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.AccesoResponseDTO;
import es.safareyes.gimnasio.modelos.Acceso;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AccesoMapper {

    Acceso toEntity(AccesoResponseDTO dto);
    AccesoResponseDTO toDTO(Acceso entity);

    List<AccesoResponseDTO> toDTO(List<Acceso> entities);
    List<Acceso> toEntity(List<AccesoResponseDTO> dtos);


}
