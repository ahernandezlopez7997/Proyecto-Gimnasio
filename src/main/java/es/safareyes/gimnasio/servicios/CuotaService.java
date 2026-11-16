package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.CuotaMapper;
import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.dtos.IngresosMensualesDTO;
import es.safareyes.gimnasio.repositorios.ICuotaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CuotaService {

    private ICuotaRepository repository;
    private CuotaMapper mapper;

//    Metodo para consultar socios con cuotas pendientes (ENDPOINT 10)
    public List<CuotaResponseDTO> consultarMorosos(Integer mes, Integer anio) {
        return repository.sociosPorPagar(mes, anio).stream()
                .map(mapper::toDTO)
                .toList();
    }

//    Informes de ingresos (ENDPOINT 16)
    public List<IngresosMensualesDTO> consultarIngresos(Integer anio) {
        return repository.ingresosCadaMesPorPlan(anio);
    }

//    Generador de cuotas (ENDPOINT 7)
    public void generarCuotasMensuales() {
        
    }

}
