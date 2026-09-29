package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Monitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMonitorRepository extends JpaRepository<Monitor, Integer> {

}
