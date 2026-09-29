package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IActividadRepository extends JpaRepository<Actividad, Integer> {

}
