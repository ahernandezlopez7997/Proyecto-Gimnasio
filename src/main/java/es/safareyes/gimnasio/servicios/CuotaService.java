package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.CuotaMapper;
import es.safareyes.gimnasio.dtos.*;
import es.safareyes.gimnasio.excepciones.ElementoDuplicado;
import es.safareyes.gimnasio.excepciones.ElementoNoEncontrado;
import es.safareyes.gimnasio.modelos.Cuota;
import es.safareyes.gimnasio.modelos.Socio;
import es.safareyes.gimnasio.repositorios.ICuotaRepository;
import es.safareyes.gimnasio.repositorios.ISocioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class CuotaService {

    private ICuotaRepository cuotaRepository;
    private CuotaMapper mapper;
    private ISocioRepository socioRepository;

//    Metodo para consultar socios con cuotas pendientes (ENDPOINT 10)
    public List<CuotaResponseDTO> consultarMorosos(Integer mes, Integer anio) {
        return cuotaRepository.sociosPorPagar(mes, anio).stream()
                .map(mapper::toDTO)
                .toList();
    }

//    Informes de ingresos (ENDPOINT 16)
    public List<IngresosMensualesDTO> consultarIngresos(Integer anio) {
        return cuotaRepository.ingresosCadaMesPorPlan(anio);
    }

//    Generador de cuotas (ENDPOINT 7)
    @Transactional
    public GeneradorCuotasDTO generarCuotasMensuales(GeneradorCuotasRequestDTO dto) {
//        Obtenemos socios activos
        LocalDateTime fechaCuota = YearMonth.of(dto.anio(), dto.mes())
                .atDay(1).atStartOfDay();

        Integer sociosInactivados = 0;
        List<Socio> socios = socioRepository.findAllByEstadoTrue();

//        Inactivar a los socios con dos o más cuotas pendientes
        for (Socio socio : socios) {
            Integer cuotasPendientes = cuotaRepository.countBySocioIdAndEstadoFalse(socio.getId());

            if (cuotasPendientes >= 2) {
                socio.setEstado(false);
                sociosInactivados++;
            }
        }

//        Generar las cuotas
        List<Cuota> cuotasGeneradas = new ArrayList<>();

//        Comprobar si el socio tiene cuota en la fecha
        for (Socio socio : socios) {
            Boolean conCuota = Boolean.TRUE.equals(
                    cuotaRepository.existeCuotaEnLaFecha(
                            socio.getId(), dto.mes(), dto.anio())
            );
//            En caso de que no tenga cuota, generarla
            if (Boolean.TRUE.equals(socio.getEstado())
                    && socio.getPlan() != null
                    && !conCuota
                    && !YearMonth.from(socio.getFechaAlta())
                    .isAfter(YearMonth.of(dto.anio(), dto.mes()))) {
                Cuota nuevaCuota = mapper.generarCuotaMensual(
                        socio.getPlan(), socio, fechaCuota);
                cuotasGeneradas.add(nuevaCuota);
            }
        }

//        Guardamos los cambios
        cuotaRepository.saveAll(cuotasGeneradas);

//        Devolvemos los cambios con los datos generados
        return new GeneradorCuotasDTO(
                cuotasGeneradas.size(),
                sociosInactivados
        );
        
    }

//    Pagado de cuotas (ENDPOINT 8)
    @Transactional
    public CuotaResponseDTO pagarCuota(Integer idCuota) {
        Cuota cuotaAPagar = cuotaRepository.findById(idCuota)
                .orElseThrow(() -> new ElementoNoEncontrado("No existe la cuota " + idCuota));

        if (Boolean.TRUE.equals(cuotaAPagar.getEstado())) {
            throw new ElementoDuplicado("La cuota ya está pagada");
        }
        cuotaAPagar.setEstado(Boolean.TRUE);
        cuotaAPagar.setFechaPago(LocalDateTime.now());
        return mapper.toDTO(cuotaAPagar);
    }

}
