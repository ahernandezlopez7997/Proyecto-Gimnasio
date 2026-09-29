package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Cuota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICuotaRepository extends JpaRepository<Cuota, Integer> {

}
