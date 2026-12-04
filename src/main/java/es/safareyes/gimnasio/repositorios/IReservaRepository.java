package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Reserva;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface IReservaRepository extends JpaRepository<Reserva, Integer> {

    Boolean existsBySocio_IdAndActividad_Id(Integer socioId, Integer actividadId);

    Integer countByActividad_Id(Integer actividadId);

    Page<Reserva> findAllBySocio_Id(Integer socioId, Pageable pageable);

    @Query("""
            SELECT CAST(COUNT(r) AS Integer)
            FROM Reserva r
            JOIN r.actividad a
            WHERE r.socio.id = :socioId
              AND a.fechaHora > :ahora
            """)
    Integer contarReservasFuturas(
            @Param("socioId") Integer socioId,
            @Param("ahora") LocalDateTime ahora
    );
}
