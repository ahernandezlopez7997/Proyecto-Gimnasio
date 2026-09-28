package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPlanRepository extends JpaRepository<Plan, Integer> {

}
