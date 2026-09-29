package es.safareyes.gimnasio;

import es.safareyes.gimnasio.modelos.Plan;
import es.safareyes.gimnasio.repositorios.IPlanRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.AutoConfigureDataJpa;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TestRepositorios {

    @Autowired
    private IPlanRepository repository;

    @Test
    void ConsultarPlan() {

        List<Plan> listaPlanes = repository.findAll();
    } // Recuerda poner aqui el breakpoint al hacer debug para ver si pasan los datos

}
