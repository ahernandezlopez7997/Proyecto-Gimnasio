package es.safareyes.gimnasio.servicios;

import es.safareyes.gimnasio.conversores.UsuarioMapper;
import es.safareyes.gimnasio.dtos.UsuarioLoginDTO;
import es.safareyes.gimnasio.dtos.UsuarioRequestDTO;
import es.safareyes.gimnasio.dtos.UsuarioResponseDTO;
import es.safareyes.gimnasio.excepciones.ElementoDuplicado;
import es.safareyes.gimnasio.excepciones.RNException;
import es.safareyes.gimnasio.modelos.Rol;
import es.safareyes.gimnasio.modelos.Usuario;
import es.safareyes.gimnasio.repositorios.IUsuarioRepository;
import es.safareyes.gimnasio.security.JWTService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@AllArgsConstructor
public class UsuarioService implements UserDetailsService {

    private IUsuarioRepository repository;
    private UsuarioMapper mapper;
    private PasswordEncoder passwordEncoder;
    private JWTService jwtService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByEmailIgnoreCase(username).orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }

    public void guardarUsuario(UsuarioRequestDTO dto){

        if (!dto.password().equals(dto.confirmPassword())){
            throw new RNException("Las contraseñas no coinciden");
        }

//        Comprobamos los email con el mismo formato
        String email = dto.email().trim().toLowerCase(Locale.ROOT);
        if (repository.existsByEmailIgnoreCase(email)){
            throw new ElementoDuplicado("El email ya está en uso");
        }

        Usuario usuario = mapper.toEntity(dto);
        usuario.setEmail(email);
        usuario.setRol(Rol.SOCIO);
        usuario.setPassword(passwordEncoder.encode(dto.password()));
        repository.save(usuario);
    }

    public UsuarioResponseDTO login (UsuarioLoginDTO dto) {

        if (!repository.existsByEmailIgnoreCase(dto.email())){
            throw new RNException("El email no existe");
        }

        Usuario usuario = repository.findByEmailIgnoreCase(dto.email()).get();

        if (!passwordEncoder.matches(dto.password(), usuario.getPassword())){
            throw new RNException("La contraseña es incorrecta");
        }

        String token = jwtService.generar(usuario);

        return new UsuarioResponseDTO(token);
    }


}
