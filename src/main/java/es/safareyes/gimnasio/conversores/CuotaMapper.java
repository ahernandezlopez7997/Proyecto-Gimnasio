package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import es.safareyes.gimnasio.modelos.Plan;
import es.safareyes.gimnasio.modelos.Socio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;
import java.util.List;

//Aqui el mapper esta usando tambien los otros mappers para mapear los objetos Plan y Socio
@Mapper(componentModel = "spring", uses = {PlanMapper.class, SocioMapper.class})
public interface CuotaMapper {

//    Entidad cuota a dto
    @Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(source = "fechaPago", target = "fechaPago", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    CuotaResponseDTO toDTO(Cuota entity);

//    Dto cuota a entidad
    @Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(source = "fechaPago", target = "fechaPago", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(target = "plan", ignore = true)
    @Mapping(target = "socio", ignore = true)
    Cuota toEntity(CuotaResponseDTO dto);

    List<Cuota> toEntity(List<CuotaResponseDTO> dtos);
    List<CuotaResponseDTO> toDTO(List<Cuota> entities);

//    Conversion para generar cuota mensual
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "precio", source = "plan.precio") //toma el precio del plan
    @Mapping(target = "fecha", source = "fecha")
    @Mapping(target = "fechaPago", ignore = true)
    @Mapping(target = "estado", constant = "false")
    @Mapping(target = "plan", source = "plan")
    @Mapping(target = "socio", source = "socio")
    Cuota generarCuotaMensual(Plan plan, Socio socio, LocalDateTime fecha);

}
