package es.safareyes.gimnasio.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "socio")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "dni")
    private String dni;

    @Column(name = "telefono")
    private Integer telefono;

    @Column(name = "fecha_alta")
    private LocalDateTime fechaAlta;

    @Column(name = "matricula")
    private String matricula;

//    Estado del socio: Activo o Inactivo
    @Column(name = "estado", nullable = false)
    private Boolean estado;

    @OneToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_plan")
    private Plan plan;

}
