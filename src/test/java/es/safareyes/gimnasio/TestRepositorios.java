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
    private IPlanRepository planRepository;

    @Test
    public void testPlan() {

        List<Plan> listaPlanes = planRepository.findAll();
    }

}
