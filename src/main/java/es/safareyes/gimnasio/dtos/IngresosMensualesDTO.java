package es.safareyes.gimnasio.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IngresosMensualesDTO {

    private Integer mes;
    private String nombrePlan;
    private Double ingresos;
}
