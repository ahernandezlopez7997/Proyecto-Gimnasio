package es.safareyes.gimnasio;

import es.safareyes.gimnasio.modelos.Plan;
import es.safareyes.gimnasio.repositorios.IPlanRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TestRepositorios {

    @Autowired
    private IPlanRepository repository;

//    ESTE ES EL TEST QUE HE USADO PARA LAS EXPLICACIONES DE LUIS
//    Test para el metodo usado con Jpa
    @Test
    void ConsultarPlanesPorNombre() {

        List<Plan> planesBasicos = repository.findAllByNombreContaining("Básico");
    }

//    Test usado con el metodo elaborado de java
    @Test
    void ConsultarPrecioPlan(){

        List<Plan> precioPlan = repository.BuscarPorPrecio(30.0);
    }

//    Test usado con el metodo nativo de SQL
    @Test
    void ConsultarNombreYPrecioPlan(){

        List<Plan> nombreYPrecioPlan = repository.BuscarPorNombreYPrecio("Básico", 29.99);
    }
}
