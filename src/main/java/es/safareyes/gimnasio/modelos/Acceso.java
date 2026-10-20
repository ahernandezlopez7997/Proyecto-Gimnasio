package es.safareyes.gimnasio.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "acceso")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Acceso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "fecha_hora_entrada")
    private LocalDateTime fechaAcceso;

    @Column(name = "fecha_hora_salida")
    private LocalDateTime fechaSalida;

//    El campo aforo no es necesario ya que siempre es 150 y se puede calcular con la consulta de plazas restantes,
//    pero lo dejo comentado porque quiero consultarle a Luis. Por ahora he permitido el null en la base de datos
//    para poder trabajar sin tener que rellenar el campo.
//    @Column(name = "aforo")
//    private Integer aforo;

//    Acceso permitido o no y la razon si es no.
    @Column(name = "permiso", nullable = false)
    private Boolean permiso;

    @ManyToOne
    @JoinColumn(name = "id_socio")
    private Socio socio;
}
