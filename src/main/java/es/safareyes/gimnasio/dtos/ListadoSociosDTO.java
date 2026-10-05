package es.safareyes.gimnasio.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ListadoSociosDTO {
    private String dni;
    private Boolean estado;
    private LocalDateTime fechaAlta;
    private String nombre;
    private String apellidos;
}
