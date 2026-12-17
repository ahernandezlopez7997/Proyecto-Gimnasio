package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.dtos.IngresosMensualesDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ICuotaRepository extends JpaRepository<Cuota, Integer> {

//    Historial de cuotas de un socio
    @Query(value = """
        SELECT c
        FROM Cuota c
        JOIN FETCH c.plan
        JOIN FETCH c.socio s
        LEFT JOIN FETCH s.usuario
        WHERE s.id = :idSocio
        ORDER BY c.fecha DESC
        """,
            countQuery = """
        SELECT COUNT(c)
        FROM Cuota c
        WHERE c.socio.id = :idSocio
        """)
    Page<Cuota> historialCuotasSocio(
            @Param("idSocio") Integer idSocio,
            Pageable pageable
    );

//    Socios morosos de un mes (ENDPOINT 10)
    @Query(value = """
    SELECT c
    FROM Cuota c
    JOIN FETCH c.plan
    JOIN FETCH c.socio
    LEFT JOIN FETCH c.socio.usuario
    WHERE c.estado = FALSE
      AND EXTRACT(MONTH FROM c.fecha) = :mes
      AND EXTRACT(YEAR FROM c.fecha) = :anio
    ORDER BY c.fecha DESC
    """)
    List<Cuota> sociosPorPagar(@Param("mes")Integer mes,
                              @Param("anio")Integer anio);

//    Informe de ingresos (ENDPOINT 16)
    @Query("""
    SELECT NEW es.safareyes.gimnasio.dtos.IngresosMensualesDTO(
           MONTH(c.fechaPago),
           c.plan.nombre,
           ROUND(SUM(c.precio), 2)
    )
    FROM Cuota c
    WHERE YEAR(c.fechaPago) = :anio
      AND c.estado = TRUE
    GROUP BY MONTH(c.fechaPago), c.plan.nombre
    ORDER BY MONTH(c.fechaPago), c.plan.nombre
    """)
    List<IngresosMensualesDTO> ingresosCadaMesPorPlan(@Param("anio") Integer anio);

//    Metodo para saber numero de impagos de un socio
    Integer countBySocioIdAndEstadoFalse(Integer socioId);

//    Metodo para comprobar si existe una cuota en un mes y anio determinados (RN-03 y RN-04)
    @Query("""
        SELECT COUNT(c) > 0 
        FROM Cuota c
        WHERE c.socio.id = :socioId
          AND MONTH(c.fecha) = :mes
          AND YEAR(c.fecha) = :anio
    """)
    Boolean existeCuotaEnLaFecha(
            @Param("socioId") Integer socioId,
            @Param("mes") Integer mes,
            @Param("anio") Integer anio
    );

//    Comprobar que el socio esta al dia de pagos
    @Query("""
        SELECT COUNT(c) > 0 
        FROM Cuota c
        WHERE c.socio.id = :socioId
          AND c.estado = true
          AND c.fecha >= :inicio
          AND c.fecha < :fin
    """)
    Boolean cuotaDelMesPagada(
            @Param("socioId") Integer socioId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fin")LocalDateTime fin
    );

//    Cuotas pendientes de meses ya vencidos (integración: estado del socio)
    @Query("""
        SELECT COUNT(c)
        FROM Cuota c
        WHERE c.socio.id = :socioId
          AND c.estado = false
          AND c.fecha < :inicioMesActual
    """)
    long contarCuotasPendientesVencidas(
            @Param("socioId") Integer socioId,
            @Param("inicioMesActual") LocalDateTime inicioMesActual
    );

}
