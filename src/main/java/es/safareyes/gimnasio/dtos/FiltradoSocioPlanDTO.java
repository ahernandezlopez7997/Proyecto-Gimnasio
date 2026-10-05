package es.safareyes.gimnasio.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FiltradoSocioPlanDTO {

    private Integer id;
    private String nombre;
    private String plan;
}
