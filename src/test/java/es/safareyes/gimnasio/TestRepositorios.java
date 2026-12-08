package es.safareyes.gimnasio;

import es.safareyes.gimnasio.dtos.ActividadResponseDTO;
import es.safareyes.gimnasio.dtos.FiltradoSocioPlanDTO;
import es.safareyes.gimnasio.dtos.IngresosMensualesDTO;
import es.safareyes.gimnasio.modelos.Cuota;
import es.safareyes.gimnasio.modelos.Permiso;
import es.safareyes.gimnasio.modelos.Plan;
import es.safareyes.gimnasio.modelos.Socio;
import es.safareyes.gimnasio.repositorios.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TestRepositorios {

    @Autowired
    private IPlanRepository planRepository;

    @Autowired
    private ISocioRepository socioRepository;

    @Autowired
    private ICuotaRepository cuotaRepository;

    @Autowired
    private IAccesoRepository accesoRepository;

    @Autowired
    private IActividadRepository actividadRepository;

    //    Test para las consultas. Puedo traer mas consultas de otros repositorios aumentando los atributos.
//    ESTE ES EL TEST QUE HE USADO PARA LAS EXPLICACIONES DE LUIS
//    Test para el metodo usado con Jpa
    @Test
    void ConsultarPlanesPorNombre() {

        List<Plan> planesBasicos = planRepository.findAllByNombreContaining("Básico");
    }

    //    Test usado con el metodo elaborado de java
    @Test
    void ConsultarPrecioPlan() {

        List<Plan> precioPlan = planRepository.BuscarPorPrecio(30.0);
    }

    //    Test para buscar el dni
    @Test
    void EncontrarSocioPorDni() {

        List<Socio> socios = socioRepository.findByDniIgnoreCase("23456789B");
    }

    @Test
    void EncontrarSocioPorNombre() {

        List<Socio> socios = socioRepository.findByUsuarioNombreContaining("David");
    }


    //    CONSULTA ENDPOINT 2
    @Test
    void ListadoDeSocios() {

        Page<Socio> listaSocios = socioRepository.filtroSocios(
                "23456789B",
                "0002BBB",
                null,
                null,
                null,
                null,
                null,
                PageRequest.of(0, 10)
        );
    }

    //    CONSULTA ENDPOINT 3
    @Test
    void FiltradoDeSocios() {

        List<FiltradoSocioPlanDTO> socioPlan = socioRepository.filtradoSocioPlan();
    }

    //    CONSULTA ENDPOINT 6
    @Test
    void ConsultarNombreYPrecioPlan() {

        List<Plan> nombreYPrecioPlan = planRepository.BuscarPorNombreYPrecio("Básico", 29.99);
    }

    //    CONSULTA ENDPOINT 9
    @Test
    void historialCuotasSocio() {
        Page<Cuota> historialCuotas = cuotaRepository
                .historialCuotasSocio(1, PageRequest.of(0, 10));
    }

    //    CONSULTA ENDPOINT 10
    @Test
    void ComprobarMorosos() {

        List<Cuota> sociosMorosos = cuotaRepository.sociosPorPagar(5, 2024);
    }

    //    CONSULTA ENDPOINT 13
//    @Test
//    void contarAccesosPermitidos() {
//
//        Integer accesosPermitidos = Math.toIntExact(accesoRepository.contarAccesosPermitidos(Permiso.PERMITIDO, 2024-06-08 10:00:00, 2024-06-08 11:45:00));
//    }

    //    CONSULTA ENDPOINT 14
    @Test
    void BuscarActividades() {
        LocalDate fecha = LocalDate.of(2024, 6, 4);
        List<ActividadResponseDTO> actividadesDisponibles = actividadRepository.actividadesConPlazasLibres(
                fecha.atStartOfDay(),
                fecha.plusDays(1).atStartOfDay()
        );
    }

    //    CONSULTA ENDPOINT 16
    @Test
    void IngresosAnualesPorPlan() {

        List<IngresosMensualesDTO> ingresosAnualesPorPlan = cuotaRepository.ingresosCadaMesPorPlan(2024);
    }


}
