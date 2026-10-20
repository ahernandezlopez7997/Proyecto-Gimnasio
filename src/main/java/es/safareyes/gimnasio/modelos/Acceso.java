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

//    Preguntar a Luis como abarco el aforo para controlarlo y si es necesario el campo
    @Column(name = "aforo")
    private Integer aforo;

//    Acceso permitido o no y la razon si es no.
    @Column(name = "permiso", nullable = false)
    private Boolean permiso;

    @ManyToOne
    @JoinColumn(name = "id_socio")
    private Socio socio;
}
