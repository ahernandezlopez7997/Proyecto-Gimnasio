package es.safareyes.gimnasio.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IngresosMensualesDTO {

    private Integer mes;
    private String nombrePlan;
    private Double ingresos;
}
