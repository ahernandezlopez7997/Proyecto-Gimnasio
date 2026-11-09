package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.dtos.FiltradoSocioPlanDTO;
import es.safareyes.gimnasio.dtos.ListadoSociosDTO;
import es.safareyes.gimnasio.modelos.Socio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISocioRepository extends JpaRepository<Socio, Integer> {

//    Los Optional sirven para manejar casos en los que el resultado de una consulta puede ser nulo
//    Cuando vas al servicio debes controlarlo con el .OrElseThrow


//    Consulta para buscar socios por DNI
//    Preguntarle a Luis si hace falta sacar un resultado único como Lista o usar Optional
    List<Socio> findByDni(String dni);

    List<Socio> findAll();

//    Lo escribo como UsuarioNombre porque es una relacion de la tabla ya que el nombre esta en usuario y no en socio
    List<Socio> findByUsuarioNombreContaining(String usuarioNombre);

//    Consulta para buscar socios por DNI y Matricula (RF - 02)
    @Query(nativeQuery = true, value = "select * from socio s  where \n" +
            "( :dni  is null or dni = :dni )\n" +
            "and \n" +
            "( :matricula is null or matricula  = :matricula )")
    List<Socio> filtroSocios(String dni, String matricula);

//    Ficha del socio con su plan
    @Query(nativeQuery = true,
            value = "SELECT \n" +
            "    s.id,\n" +
            "    u.nombre AS Nombre,\n" +
            "    p.nombre AS Plan\n" +
            "FROM socio s\n" +
            "join usuario u on u.id = s.id_usuario \n" +
            "JOIN plan p ON s.id_plan  = p.id\n" +
            "WHERE s.id = 3")
    List<FiltradoSocioPlanDTO> filtradoSocioPlan();

//    Lista de socios activos
    List<Socio> findAllByEstadoTrue();

}
