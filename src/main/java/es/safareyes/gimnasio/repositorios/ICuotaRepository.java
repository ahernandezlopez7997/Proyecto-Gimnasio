package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.dtos.IngresosMensualesDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

//    Informa de ingresos (ENDPOINT 16)
    @Query("""
    SELECT MONTH(c.fechaPago) AS mes,
           c.plan.nombre AS nombrePlan,
           SUM(c.precio) AS ingresos
    FROM Cuota c
    WHERE YEAR(c.fechaPago) = :anio
      AND c.estado = true
    GROUP BY MONTH(c.fechaPago), c.plan.nombre
    ORDER BY MONTH(c.fechaPago), c.plan.nombre
    """)
    List<IngresosMensualesDTO> ingresosCadaMesPorPlan(@Param("anio") Integer anio);

//    Consulta de los informes (comprobar con la de arriba)
//    SELECT EXTRACT(MONTH FROM c.fecha_pago)::int AS mes,
//    p.id                                  AS id_plan,
//    p.nombre                              AS plan,
//    COUNT(c.id)                           AS cuotas_pagadas,
//    SUM(c.precio)                         AS ingresos
//    FROM cuota c
//    JOIN plan p ON p.id = c.id_plan
//    WHERE c.estado = true
//    AND c.fecha_pago >= make_date(:anio, 1, 1)
//    AND c.fecha_pago <  make_date(:anio + 1, 1, 1)
//    GROUP BY EXTRACT(MONTH FROM c.fecha_pago), p.id, p.nombre
//    ORDER BY mes, p.nombre;
}
