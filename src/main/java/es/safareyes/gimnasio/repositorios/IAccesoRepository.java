package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Acceso;
import es.safareyes.gimnasio.modelos.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IAccesoRepository extends JpaRepository<Acceso, Integer> {

//    Esta consulta muestra los accesos permitidos y que la persona aun esta dentro del gimnasio.
    @Query("""
    SELECT COUNT(a)
    FROM Acceso a
    WHERE a.permiso = :permiso
        AND a.fechaAcceso >= :inicio
        AND a.fechaAcceso < :fin
        AND a.fechaSalida IS NULL
    """)
    Integer contarAccesosPermitidos(
            @Param("permiso") Permiso permiso,
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin
    );

//    Consultar socios por id
    List<Acceso> findBySocioId(Integer socioId);

//    Consulta si el socio esta dentro del gimnasio
    @Query("""
        SELECT COUNT(a) > 0
        FROM Acceso a
        WHERE a.socio.id = :socioId
          AND a.permiso = :permiso
          AND a.fechaAcceso IS NOT NULL
          AND a.fechaSalida IS NULL
    """)
    Boolean YaEstaDentroDelGimnasio(
            @Param("socioId") Integer id,
            @Param("permiso") Permiso permiso
            );

//    Consulta del acceso de socios dentro del gimnasio
    @Query("""
        SELECT a
        FROM Acceso a
        WHERE a.socio.id = :socioId
          AND a.permiso = :permiso
          AND a.fechaAcceso IS NOT NULL
          AND a.fechaSalida IS NULL
        ORDER BY a.fechaAcceso DESC
    """)
    List<Acceso> buscarSociosDentroDelGimnasio(
            @Param("socioId") Integer socioId,
            @Param("permiso") Permiso permiso
    );
}
