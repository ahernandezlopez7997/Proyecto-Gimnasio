package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.ReservaMapper;
import es.safareyes.gimnasio.dtos.ReservaRequestDTO;
import es.safareyes.gimnasio.dtos.ReservaResponseDTO;
import es.safareyes.gimnasio.excepciones.ElementoNoEncontrado;
import es.safareyes.gimnasio.excepciones.RNException;
import es.safareyes.gimnasio.modelos.Actividad;
import es.safareyes.gimnasio.modelos.Reserva;
import es.safareyes.gimnasio.modelos.Socio;
import es.safareyes.gimnasio.repositorios.IActividadRepository;
import es.safareyes.gimnasio.repositorios.ICuotaRepository;
import es.safareyes.gimnasio.repositorios.IReservaRepository;
import es.safareyes.gimnasio.repositorios.ISocioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class ReservaService {

    private IReservaRepository repository;
    private ISocioRepository socioRepository;
    private IActividadRepository actividadRepository;
    private ICuotaRepository cuotaRepository;
    private ReservaMapper mapper;

    @Transactional
    public ReservaResponseDTO reservar(Integer idActividad, ReservaRequestDTO dto){

//        Comprobamos que existe el socio y la actividad
        Socio socio = socioRepository.findById(dto.idSocio())
                .orElseThrow(() -> new ElementoNoEncontrado("Socio no encontrado"));

        Actividad actividad = actividadRepository.findById(idActividad)
                .orElseThrow(() -> new ElementoNoEncontrado("Actividad no encontrada"));

//        Comprobamos el estado del socio
        if (!Boolean.TRUE.equals(socio.getEstado())){
            throw new RNException("El socio está inactivo");
        }

//        Comprobamos el tipo de plan del socio
        if (!Integer.valueOf(2).equals(socio.getPlan().getTipo())){
            throw new RNException("Solo los socios Premium pueden reservar");
        }

//        Anotamos la fecha y el primer dia de ese mes
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime inicioMes = ahora.toLocalDate().withDayOfMonth(1).atStartOfDay();

//        Comprobamos que el socio está al corriente de pago
        if (!Boolean.TRUE.equals(cuotaRepository.cuotaDelMesPagada(socio.getId(), inicioMes, inicioMes.plusMonths(1)))){
            throw new RNException("El socio no está al corriente de pago");
        }

//        Controlamos si el socio ya habia reservado
        if (Boolean.TRUE.equals(repository.existsBySocio_IdAndActividad_Id(
                socio.getId(),actividad.getId()))){
            throw new RNException("El socio ya tiene una reserva para esta actividad");
        }

//        Controlamos si ya tiene 3 reservas
        Integer numReservas = repository.contarReservasFuturas(socio.getId(),ahora);
        if (numReservas >= 3){
            throw new RNException("El socio ya tiene 3 reservas para este mes");
        }

//        Conprobamos si hay plazas disponibles
        Integer plazasOcupadas = repository.countByActividad_Id(actividad.getId());
        if (plazasOcupadas >= actividad.getPlazas()){
            throw new RNException("No hay plazas disponibles para esta actividad");
        }

        Reserva reserva = mapper.toEntity(socio, actividad, ahora);
        Reserva reservaGuardada = repository.save(reserva);

        return mapper.toDTO(reservaGuardada);
    }
}
