package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.dtosIntegracion.EstadoSocioResponse;
import es.safareyes.gimnasio.excepciones.DniNoValidoException;
import es.safareyes.gimnasio.excepciones.RecursoNoEncontradoException;
import es.safareyes.gimnasio.modelos.Socio;
import es.safareyes.gimnasio.repositorios.ICuotaRepository;
import es.safareyes.gimnasio.repositorios.ISocioRepository;
import es.safareyes.gimnasio.validaciones.DniValidador;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Service
@AllArgsConstructor
@Slf4j
public class SocioIntegracionService {

    private final ISocioRepository socioRepository;
    private final ICuotaRepository cuotaRepository;

    @Transactional(readOnly = true)
    public EstadoSocioResponse consultarEstado(String dni) {
        // 1 · Valida el formato del DNI (número + letra correcta). Si está mal,
        // lanza la excepción que tu advice convierte en 400.
        if (dni == null || dni.isBlank()) {
            throw new DniNoValidoException("El DNI es obligatorio");
        }
        String dniNormalizado = dni.trim().toUpperCase(Locale.ROOT);
        if (!DniValidador.esValido(dniNormalizado)) {
            throw new DniNoValidoException("El DNI no es válido: " + dni);
        }

        // 2 · Busca el socio por DNI. Si no existe, lanza RecursoNoEncontradoException
        // (tu advice ya la convierte en 404).
        List<Socio> socios = socioRepository.findByDniIgnoreCase(dniNormalizado);
        if (socios.isEmpty()) {
            throw new RecursoNoEncontradoException("No existe un socio con el dni " + dniNormalizado);
        }
        Socio socio = socios.get(0);

        // 3 · ¿Está al corriente? Cuenta sus cuotas en estado PENDIENTE cuyo mes
        // ya haya vencido. Si hay cero, está al corriente.
        // Hazlo con una consulta del repositorio, no trayendo todas las cuotas.
        LocalDateTime inicioMesActual = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        long pendientesVencidas = cuotaRepository
                .contarCuotasPendientesVencidas(socio.getId(), inicioMesActual);
        boolean alCorriente = pendientesVencidas == 0;

        // 4 · Devuelve el DTO con el dni, si está ACTIVO, si está al corriente
        // y el nombre de su plan. Nada más.
        return new EstadoSocioResponse(
                dniNormalizado,
                Boolean.TRUE.equals(socio.getEstado()),
                alCorriente,
                socio.getPlan() == null ? null : socio.getPlan().getNombre()
        );
    }
}
