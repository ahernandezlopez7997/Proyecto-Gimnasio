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
//    @Query("select c from Cuota c where c.socio.id = :idSocio order by c.fecha desc")
//    Page<Cuota> historialCuotasSocio(@Param("idSocio") Integer idSocio, Pageable pageable);

    @Query(
            value = """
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
        """
    )
    Page<Cuota> historialCuotasSocio(
            @Param("idSocio") Integer idSocio,
            Pageable pageable
    );

//    Socios morosos de un mes
    @Query("select c from Cuota c join Socio s on s.id = c.socio.id " +
            "join Usuario u on u.id = s.usuario.id where c.estado = false " +
            "and extract(month from c.fecha) = 5 " +
            "and extract(year from c.fecha) = 2024 ")
    List<Cuota> sociosPorPagar(@Param("mes")Integer mes,
                              @Param("anio")Integer anio);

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

    List<Cuota> findAll();

}
