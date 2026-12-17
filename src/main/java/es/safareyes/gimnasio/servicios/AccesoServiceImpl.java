package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.AccesoMapper;
import es.safareyes.gimnasio.dtos.AccesoRequestDTO;
import es.safareyes.gimnasio.dtos.AccesoResponseDTO;
import es.safareyes.gimnasio.dtos.AccesoSalidaDTO;
import es.safareyes.gimnasio.dtos.AforoActualDTO;
import es.safareyes.gimnasio.dtosIntegracion.ResultadoIntegracion;
import es.safareyes.gimnasio.excepciones.ElementoNoEncontrado;
import es.safareyes.gimnasio.excepciones.RNException;
import es.safareyes.gimnasio.modelos.Acceso;
import es.safareyes.gimnasio.modelos.Permiso;
import es.safareyes.gimnasio.modelos.Socio;
import es.safareyes.gimnasio.repositorios.IAccesoRepository;
import es.safareyes.gimnasio.repositorios.ICuotaRepository;
import es.safareyes.gimnasio.repositorios.ISocioRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class AccesoServiceImpl implements IAccesoService {

    private IAccesoRepository accesoRepository;
    private ICuotaRepository cuotaRepository;
    private ISocioRepository socioRepository;
    private AccesoMapper mapper;
    private final BonificacionParkingService bonificacionParkingService;

    //    Consultamos el aforo a lo largo del dia
    @Override
    public AforoActualDTO consultarAforo() {
        LocalDateTime inicio = LocalDate.now().atStartOfDay();
        LocalDateTime fin = LocalDate.now().plusDays(1).atStartOfDay();
        Integer accesosPermitidos = accesoRepository.contarAccesosPermitidos(Permiso.PERMITIDO, inicio, fin);

        return new AforoActualDTO(accesosPermitidos, 150);
    }

    //    Metodo para registrar la entrada de un socio (ENDPOINT 11)
    @Override
    @Transactional
    public AccesoResponseDTO registrarEntrada(AccesoRequestDTO dto) {
//        Buscamos el socio
        List<Socio> socios = socioRepository.findByDniIgnoreCase(dto.dni().trim());

//        Si no existe el socio, lanzamos una excepcion
        if (socios.isEmpty()) {
            throw new ElementoNoEncontrado("No existe un socio con el dni " + dto.dni());
        }

//        Guardamos el intento de acceso y gestionamos los intervalos
        Socio socio = socios.get(0);
        LocalDateTime ahora = LocalDateTime.now();

        LocalDate hoy = ahora.toLocalDate();
        LocalDateTime inicioDia = hoy.atStartOfDay();
        LocalDateTime finDia = hoy.plusDays(1).atStartOfDay();

        LocalDateTime inicioMes = hoy.withDayOfMonth(1).atStartOfDay();
        LocalDateTime finMes = inicioMes.plusMonths(1);

        Integer aforoActual = accesoRepository.contarAccesosPermitidos(
                Permiso.PERMITIDO, inicioDia, finDia
        );

        Permiso permiso;

        if (!Boolean.TRUE.equals(socio.getEstado())) {
            permiso = Permiso.INACTIVO;
        } else if (!Boolean.TRUE.equals(cuotaRepository.cuotaDelMesPagada(
                socio.getId(), inicioMes, finMes))) {
            permiso = Permiso.CUOTA_PENDIENTE;
        } else if (Boolean.TRUE.equals(accesoRepository.YaEstaDentroDelGimnasio(
                socio.getId(), Permiso.PERMITIDO))) {
            permiso = Permiso.YA_DENTRO;
        } else if (aforoActual >= 150) {
            permiso = Permiso.AFORO_COMPLETO;
        } else {
            permiso = Permiso.PERMITIDO;
        }

        Acceso acceso = new Acceso();
        acceso.setSocio(socio);
        acceso.setFechaAcceso(ahora);
        acceso.setPermiso(permiso);

        Acceso accesoGuardado = accesoRepository.save(acceso);

//        Solo se pide bonificación si el acceso ha salido PERMITIDO.
//        El acceso ya está guardado y no se guarda dos veces: aunque ParkControl
//        falle, la entrada queda registrada igualmente.
        ResultadoIntegracion integracion = ResultadoIntegracion.noAplica(
                BonificacionParkingService.SERVICIO, "El acceso no fue permitido");
        if (accesoGuardado.getPermiso() == Permiso.PERMITIDO) {
            integracion = bonificacionParkingService.bonificar(
                    socio, accesoGuardado.getId().longValue());
        }

        AccesoResponseDTO respuesta = mapper.toDTO(accesoGuardado);
        return new AccesoResponseDTO(
                respuesta.id(),
                respuesta.fechaAcceso(),
                respuesta.permiso(),
                respuesta.idSocio(),
                integracion
        );
    }

//    Metodo para controlar las salidas del gimnasio
    @Override
    @Transactional
    public AccesoSalidaDTO registrarSalida(AccesoRequestDTO dto) {
        List<Socio> socios = socioRepository.findByDniIgnoreCase(dto.dni().trim());

        if (socios.isEmpty()) {
            throw new ElementoNoEncontrado("No se ha encontrado ningún socio con el DNI " + dto.dni());
        }

//        Una vez que se ha encontrado el socio lo guardamos en la variable.
        Socio socio = socios.get(0);

        List<Acceso> accesosAbiertos = accesoRepository
                .buscarSociosDentroDelGimnasio(socio.getId(), Permiso.PERMITIDO);

        if (accesosAbiertos.isEmpty()) {
            throw new RNException("El socio no está dentro del gimnasio");
        }

        Acceso acceso = accesosAbiertos.get(0);
        acceso.setFechaSalida(LocalDateTime.now());

        return mapper.toSalidaDTO(acceso);
    }


}
