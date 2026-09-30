package es.safareyes.gimnasio.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "actividad")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "fecha_hora")
    private LocalDateTime fechaHora;

    @Column(name = "duracion")
    private LocalDateTime duracion;

    @Column(name = "sala")
    private Integer sala;

    @Column(name = "plazas")
    private Integer plazas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_monitor")
    private Monitor monitor;

}
