package es.safareyes.gimnasio.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cuota")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Cuota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "precio")
    private Double precio; //He tenido que ponerlo como double porque me daba error de tipo de dato (comentar con Luis)

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "fecha_pago")
    private LocalDateTime fechaPago;

//    Estado de la cuota: Pagado o no pagado
    @Column(name = "estado")
    private Boolean estado;

    @ManyToOne
    @JoinColumn(name = "id_plan")
    private Plan plan;

    @ManyToOne
    @JoinColumn(name = "id_socio")
    private Socio socio;


}
