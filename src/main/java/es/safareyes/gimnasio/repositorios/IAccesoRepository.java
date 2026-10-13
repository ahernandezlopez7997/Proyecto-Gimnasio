package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Acceso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAccesoRepository extends JpaRepository<Acceso, Integer> {

//    Esta consulta muestra los accesos permitidos y que la persona aun esta dentro del gimnasio.
    List<Acceso> findByFechaAccesoIsNotNullAndFechaSalidaIsNullAndPermisoTrue();

    @Query(value = """
        SELECT 150 - COUNT(*)
        FROM acceso a
        WHERE a.fecha_hora_entrada IS NOT NULL
          AND a.fecha_hora_salida IS NULL
          AND a.permiso = TRUE
        """, nativeQuery = true)
    Long obtenerPlazasRestantes();


}
