package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.dtos.UsuarioLoginDTO;
import es.safareyes.gimnasio.dtos.UsuarioRequestDTO;
import es.safareyes.gimnasio.dtos.UsuarioResponseDTO;
import es.safareyes.gimnasio.servicios.UsuarioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/usuarios")
public class UsuarioController {

    private UsuarioService service;


    @PostMapping("/registro")
    public void registrarUsuario(@Valid @RequestBody UsuarioRequestDTO dto) {
        service.guardarUsuario(dto);
    }

//    No puede ser void porque nos tiene que devolver el token
    @PostMapping("/login")
    public UsuarioResponseDTO login(@RequestBody UsuarioLoginDTO dto) {
        return service.login(dto);
    }

}
