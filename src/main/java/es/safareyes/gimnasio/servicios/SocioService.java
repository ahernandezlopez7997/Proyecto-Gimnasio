package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.CuotaMapper;
import es.safareyes.gimnasio.conversores.SocioMapper;
import es.safareyes.gimnasio.dtos.CuotaResponseDTO;
import es.safareyes.gimnasio.dtos.SocioRequestDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.dtos.SocioUpdateRequestDTO;
import es.safareyes.gimnasio.excepciones.ElementoDuplicado;
import es.safareyes.gimnasio.excepciones.ElementoNoEncontrado;
import es.safareyes.gimnasio.modelos.Rol;
import es.safareyes.gimnasio.modelos.Socio;
import es.safareyes.gimnasio.modelos.Usuario;
import es.safareyes.gimnasio.repositorios.ICuotaRepository;
import es.safareyes.gimnasio.repositorios.IPlanRepository;
import es.safareyes.gimnasio.repositorios.ISocioRepository;
import es.safareyes.gimnasio.repositorios.IUsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Service
@AllArgsConstructor
public class SocioService {

    private ISocioRepository socioRepository;
    private ICuotaRepository cuotaRepository;
    private IUsuarioRepository usuarioRepository;
    private IPlanRepository planRepository;
    private SocioMapper socioMapper;
    private CuotaMapper cuotaMapper;
    private UsuarioService usuarioService;

//    Consultamos socio por los distintos parametros (ENDPOINT 2)
    public Page<SocioResponseDTO> consultarSocio(
            String dni,
            String matricula,
            Boolean estado,
            Integer idPlan,
            String nombre,
            LocalDate fechaAlta,
            Pageable pageable
    ) {
        LocalDateTime fechaAltaInicio = fechaAlta == null ? null : fechaAlta.atStartOfDay();
        LocalDateTime fechaAltaFin = fechaAlta == null ? null : fechaAlta.plusDays(1).atStartOfDay();
        String dniNormalizado = dni == null || dni.isBlank()
                ? null
                : dni.trim().toUpperCase(Locale.ROOT);
        String nombreUsuarioNormalizado = nombre == null || nombre.isBlank()
                ? null
                : nombre.trim();

        return socioRepository.filtroSocios(
                        dniNormalizado,
                        matricula,
                        estado,
                        idPlan,
                        nombreUsuarioNormalizado,
                        fechaAltaInicio,
                        fechaAltaFin,
                        pageable
                )
                .map(socioMapper::toDTO);
    }

//    Ficha del socio (ENDPOINT 3)
    public SocioResponseDTO fichaSocio(Integer id) {
        return socioMapper.toDTO(socioRepository.findById(id)
                .orElseThrow(() -> new ElementoNoEncontrado("No existe el socio indicado")));
    }

    public SocioResponseDTO fichaPropia(Integer usuarioId) {
        return socioMapper.toDTO(buscarSocioPropio(usuarioId));
    }

//    Dar de alta un socio (ENDPOINT 1)
    @Transactional
    public void altaSocio(SocioRequestDTO dto) {
        String dniNormalizado = dto.dni().trim().toUpperCase(Locale.ROOT);

//        Comprobamos que no existe un socio con ese DNI, ignorando mayúsculas y minúsculas
        List<Socio> socios = socioRepository.findByDniIgnoreCase(dniNormalizado);
        if (!socios.isEmpty()){
            throw new ElementoDuplicado("Ya existe un socio con ese DNI");
        }

//        Copiamos datos del DTO a la entidad
        Socio socioNuevo = socioMapper.toEntity(dto);
        socioNuevo.setDni(dniNormalizado);
//        La fecha se inicializa con la fecha actual
        socioNuevo.setFechaAlta(LocalDateTime.now());

//        El DTO trae los IDs y la entidad asigna las relaciones
        socioNuevo.setPlan(planRepository.findById(dto.idPlan())
                .orElseThrow(() -> new ElementoNoEncontrado("No existe el plan indicado")));
        Usuario usuario = usuarioService.crearUsuario(dto.usuario(), Rol.SOCIO);
        socioNuevo.setUsuario(usuario);

//        Se guarda y se convierte la entidad a DTO response.
        socioRepository.save(socioNuevo);
    }

//    Modificar contacto, plan o matricula de socio (ENDPOINT 4)
    @Transactional
    public void modificarSocio(Integer id, SocioUpdateRequestDTO dto) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new ElementoNoEncontrado("No existe el socio indicado"));

        String email = dto.email().trim().toLowerCase(Locale.ROOT);
        String emailActual = socio.getUsuario().getEmail().trim();

        if (!email.equalsIgnoreCase(emailActual) && usuarioRepository.existsByEmailIgnoreCaseAndIdNot(email, socio.getUsuario().getId())){
            throw new ElementoDuplicado("Ya existe un usuario con ese email");
        }

        socioMapper.actualizarDatos(dto, socio);

        socio.setPlan(planRepository.findById(dto.idPlan())
                .orElseThrow(() -> new ElementoNoEncontrado("No existe el plan indicado")));

        socioRepository.save(socio);

        socio.getUsuario().setEmail(email);
        usuarioRepository.save(socio.getUsuario());
    }

//    Metodo de borrado fisico
//    public void eliminarSocioFisico(Integer id) {
////        Recordar que cuando hay excepciones como esta el codigo no se, es como un break
////        FindById no funciona en ids de una relacion, habra que hacer consulta
//        socioRepository.findById(id)
//                .orElseThrow(() -> new ElementoNoEncontrado("No existe el socio indicado"));
//

////        Reglas de negocio para borrado si existen

//    Metodo de borrado logico (ENDPOINT 5)
//    Alternar estado de socio? Un socio inactivo que pague atrasos sigue sin poder entrar
    public void cambiarEstadoSocio(Integer id, Boolean estado) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new ElementoNoEncontrado("No existe el socio indicado"));
        socio.setEstado(estado);
        socioRepository.save(socio);

    }

//    Consultar cuotas de socio (ENDPOINT 6)
    public Page<CuotaResponseDTO> consultarCuotas(Integer id, Pageable pageable) {
        if (!socioRepository.existsById(id)){
            throw new ElementoNoEncontrado("No existe el socio indicado");
        }
        return cuotaRepository.historialCuotasSocio(id, pageable)
                .map(cuotaMapper::toDTO);
    }

    public Page<CuotaResponseDTO> consultarCuotasPropias(Integer usuarioId, Pageable pageable) {
        Socio socio = buscarSocioPropio(usuarioId);
        return cuotaRepository.historialCuotasSocio(socio.getId(), pageable)
                .map(cuotaMapper::toDTO);
    }

    private Socio buscarSocioPropio(Integer usuarioId) {
        return socioRepository.findByUsuario_Id(usuarioId)
                .orElseThrow(() -> new ElementoNoEncontrado("No existe un socio asociado al usuario autenticado"));
    }

    public Boolean esPropio(Integer idSocio, Authentication authentication) {
        if (authentication == null || !(authentication.getPrincipal() instanceof Usuario usuario)) {
            return false;
        }
        return socioRepository.findById(idSocio)
                .map(socio -> socio.getUsuario().getId().equals(usuario.getId()))
                .orElse(false);
    }

}
