package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.dtos.ActividadResponseDTO;
import es.safareyes.gimnasio.modelos.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IActividadRepository extends JpaRepository<Actividad, Integer> {

//    Lista de actividades con plazas libres para una fecha concreta (ENDPOINT 14)

    @Query("""
    SELECT new es.safareyes.gimnasio.dtos.ActividadResponseDTO(
        a.id,
        a.nombre,
        a.fechaHora,
        a.sala,
        a.plazas,
        COUNT(r.id),
        a.plazas - COUNT(r.id)
    )
    FROM Actividad a
    LEFT JOIN Reserva r ON r.actividad = a
    WHERE a.fechaHora >= :inicio
      AND a.fechaHora < :fin
    GROUP BY a.id, a.nombre, a.fechaHora, a.sala, a.plazas
    HAVING COUNT(r.id) < a.plazas
    ORDER BY a.fechaHora
    """)
    List<ActividadResponseDTO> actividadesConPlazasLibres(
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin
    );












//    @Query(value = """
//        SELECT a.id,
//               a.nombre,
//               a.fecha_hora,
//               a.sala,
//               a.plazas,
//               COUNT(r.id),
//               a.plazas - COUNT(r.id)
//        FROM actividad a
//        LEFT JOIN reserva r ON r.id_actividad = a.id
//        WHERE a.fecha_hora >= CAST(:fecha AS date)
//          AND a.fecha_hora <  CAST(:fecha AS date) + INTERVAL '1 day'
//        GROUP BY a.id, a.nombre, a.fecha_hora, a.sala, a.plazas
//        ORDER BY a.fecha_hora
//        """, nativeQuery = true)
//    List<Actividad> actividadesConPlazasLibres(@Param("fecha") LocalDate fecha);

}
