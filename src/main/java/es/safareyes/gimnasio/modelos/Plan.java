package es.safareyes.gimnasio.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "plan")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

//    Esta columna
    @Column(name = "tipo")
    private Integer tipo;

    @Column(name = "precio_mensual")
    private Double precio; //He tenido que ponerlo como double porque me daba error de tipo de dato

}
