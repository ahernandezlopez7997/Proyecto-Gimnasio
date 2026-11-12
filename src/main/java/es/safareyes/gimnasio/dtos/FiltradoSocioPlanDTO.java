package es.safareyes.gimnasio.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FiltradoSocioPlanDTO {

    private Integer id;
    private String nombre;
    private String plan;
}
