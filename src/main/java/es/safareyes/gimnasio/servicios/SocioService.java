package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.SocioMapper;
import es.safareyes.gimnasio.dtos.SocioRequestDTO;
import es.safareyes.gimnasio.dtos.SocioResponseDTO;
import es.safareyes.gimnasio.dtos.SocioUpdateRequestDTO;
import es.safareyes.gimnasio.modelos.Socio;
import es.safareyes.gimnasio.repositorios.IPlanRepository;
import es.safareyes.gimnasio.repositorios.ISocioRepository;
import es.safareyes.gimnasio.repositorios.IUsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class SocioService {

    private ISocioRepository socioRepository;
    private IUsuarioRepository usuarioRepository;
    private IPlanRepository planRepository;
    private SocioMapper mapper;

//    Consultamos todos los socios de la base de datos y lo conviertimos a DTOs para devolverlos al controlador.
    public List<SocioResponseDTO> consultarSocios() {
        return mapper.toDTO(socioRepository.findAll());
    }

//    Consultamos socio por el id
    public SocioResponseDTO consultarSocio(Integer id) {
        return mapper.toDTO(socioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus
                        .NOT_FOUND, "No existe el socio indicado")));
    }

    public void altaSocio(SocioRequestDTO dto) {
//        Copiamos datos del DTO a la entidad
        Socio socioNuevo = mapper.toEntity(dto);

//        La fecha se inicializa con la fecha actual
        socioNuevo.setFechaAlta(LocalDateTime.now());

//        El DTO trae los IDs y la entidad asigna las relaciones
        socioNuevo.setUsuario(usuarioRepository.findById(dto.idUsuario())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus
                        .NOT_FOUND, "No existe el plan indicado")));

        socioNuevo.setPlan(planRepository.findById(dto.idPlan())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus
                        .NOT_FOUND, "No existe el plan indicado")));

//        Se guarda y se convierte la entidad a DTO response.
        Socio guardarSocio = socioRepository.save(socioNuevo);
    }

//    Modificar contacto, plan o matricula de socio
    public void modificarSocio(Integer id, SocioUpdateRequestDTO dto) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus
                        .NOT_FOUND, "No existe el socio indicado"));

        mapper.actualizarDatos(dto, socio);

        socio.setPlan(planRepository.findById(dto.idPlan())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus
                        .NOT_FOUND, "No existe el plan indicado")));

        socioRepository.save(socio);

        socio.getUsuario().setEmail(dto.email());
        usuarioRepository.save(socio.getUsuario());
    }

    public void eliminarSocio(Integer id) {
        socioRepository.deleteById(id);
    }


}
