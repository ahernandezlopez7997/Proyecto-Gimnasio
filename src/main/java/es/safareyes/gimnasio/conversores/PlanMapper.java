package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.PlanResponseDTO;
import es.safareyes.gimnasio.modelos.Plan;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PlanMapper {

//    Te convierte Los dtos a entitys y viceversa, ademas de listas de ambos
    Plan toEntity(PlanResponseDTO dto);
    PlanResponseDTO toDTO(Plan entity);

    List<Plan> toEntity(List<PlanResponseDTO> dtos);
    List<PlanResponseDTO> toDTO(List<Plan> entities);

    /**
     * Las etiquetas tienen que ser iguales, si no lo son, se puede usar
     * @Mapping para mapear los atributos de un objeto a otro.
     * @Mapping(source = "id", target = "idPlan")
     * PlanResponseDTO toDTO(Plan entity);
     *
     */



}
