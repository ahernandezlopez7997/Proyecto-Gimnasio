package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Acceso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAccesoRepository extends JpaRepository<Acceso, Integer> {

}
