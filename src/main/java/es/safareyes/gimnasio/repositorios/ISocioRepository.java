package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.modelos.Socio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISocioRepository extends JpaRepository<Socio, Integer> {

//    Consulta para buscar socios por DNI
//    Preguntarle a Luis si hace falta sacar un resultado único como Lista o usar Optional
    List<Socio>findByDni(String dni);

//    Lo escribo como UsuarioNombre porque es una relacion de la tabla ya que el nombre esta en usuario y no en socio
    List<Socio>findByUsuarioNombreContaining(String usuarioNombre);



}
