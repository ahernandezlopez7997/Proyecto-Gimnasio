package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Acceso;
import es.safareyes.gimnasio.modelos.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAccesoRepository extends JpaRepository<Acceso, Integer> {

//    Esta consulta muestra los accesos permitidos y que la persona aun esta dentro del gimnasio.

    @Query("""
    SELECT COUNT(a)
    FROM Acceso a
    WHERE a.fechaAcceso IS NOT NULL
      AND a.fechaSalida IS NULL
      AND a.permiso = :permiso
    """)
    long contarAccesosPermitidos(@Param("permiso") Permiso permiso);

}
