package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IPlanRepository extends JpaRepository<Plan, Integer> {

//    ESTE REPOSITORIO SE HA USADO PARA LAS EXPLICACIONES DE LUIS. ESTAN COMPROBADOS Y FUNCIONANDO
//    Consulta mediante el uso de Jpa
    List<Plan> findAllByNombreContaining(String nombre);

//    Consulta elaborada mediante objeto java
//    Busca mediante el objeto java, por eso es Plan y no plan
    @Query("SELECT p FROM Plan p where p.precio > 30")
    List<Plan> BuscarPorPrecio(@Param("precio") double precio);




//    Planes y precios (ENDPOINT 6)
    @Query(value = "SELECT * FROM plan " +
            "WHERE (:nombre IS NULL OR nombre LIKE CONCAT('%', :nombre, '%')) " +
            "AND (:precio IS NULL OR precio_mensual = :precio)",
            nativeQuery = true)
    List<Plan> BuscarPorNombreYPrecio(@Param("nombre") String nombre, @Param("precio") Double precio);


}
