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
        select c
        from Cuota c
        join fetch c.plan
        join fetch c.socio s
        left join fetch s.usuario
        where s.id = :idSocio
        order by c.fecha desc
        """,
            countQuery = """
        select count(c)
        from Cuota c
        where c.socio.id = :idSocio
        """)
    Page<Cuota> historialCuotasSocio(
            @Param("idSocio") Integer idSocio,
            Pageable pageable
    );

//    Socios morosos de un mes (ENDPOINT 10)
    @Query(value = """
    select c
    from Cuota c
    join fetch c.plan
    join fetch c.socio
    left join fetch c.socio.usuario
    where c.estado = false
      and extract(month from c.fecha) = :mes
      and extract(year from c.fecha) = :anio
    order by c.fecha desc
    """)
    List<Cuota> sociosPorPagar(@Param("mes")Integer mes,
                              @Param("anio")Integer anio);

//    Informe de ingresos (ENDPOINT 16)
    @Query("""
    SELECT new es.safareyes.gimnasio.dtos.IngresosMensualesDTO(
           MONTH(c.fechaPago),
           c.plan.nombre,
           ROUND(SUM(c.precio), 2)
    )
    FROM Cuota c
    WHERE YEAR(c.fechaPago) = :anio
      AND c.estado = true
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

}
