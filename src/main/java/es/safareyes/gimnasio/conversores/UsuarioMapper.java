package es.safareyes.gimnasio.conversores;

import es.safareyes.gimnasio.dtos.UsuarioRequestDTO;
import es.safareyes.gimnasio.modelos.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "password", ignore = true)
    Usuario toEntity(UsuarioRequestDTO dto);

    UsuarioRequestDTO toDto(Usuario usuario);
}
