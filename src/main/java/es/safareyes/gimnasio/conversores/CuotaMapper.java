package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

//Aqui el mapper esta usando tambien los otros mappers para mapear los objetos Plan y Socio
@Mapper(componentModel = "spring", uses = {PlanMapper.class, SocioMapper.class})
public interface CuotaMapper {

    @Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(source = "fechaPago", target = "fechaPago", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    CuotaResponseDTO toDTO(Cuota entity);

    @Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(source = "fechaPago", target = "fechaPago", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(target = "plan", ignore = true)
    @Mapping(target = "socio", ignore = true)
    Cuota toEntity(CuotaResponseDTO dto);

    List<Cuota> toEntity(List<CuotaResponseDTO> dtos);
    List<CuotaResponseDTO> toDTO(List<Cuota> entities);
}
