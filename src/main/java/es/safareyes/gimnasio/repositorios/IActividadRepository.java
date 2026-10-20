package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IActividadRepository extends JpaRepository<Actividad, Integer> {

//    Lista de actividades con plazas libres para una fecha concreta
    @Query(value = """
            SELECT a.*
            FROM actividad a
            WHERE CAST(a.fecha_hora AS date) = :fecha
              AND a.plazas > (
                  SELECT COUNT(*)
                  FROM reserva r
                  WHERE r.id_actividad = a.id)
            ORDER BY a.fecha_hora
            """, nativeQuery = true)
    List<Actividad> actividadesConPlazasLibres(@Param("fecha") LocalDate fecha);

}
