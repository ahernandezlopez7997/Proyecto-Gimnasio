package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.dtos.FiltradoSocioPlanDTO;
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
//    Aqui se usa JPQL para hacer una consulta especifica sin cargar la entidad completa
    @Query("""
    SELECT new es.safareyes.gimnasio.dtos.FiltradoSocioPlanDTO(
        s.id,
        u.nombre,
        p.nombre
    )
    FROM Socio s
    JOIN s.usuario u
    JOIN s.plan p
    WHERE s.id = 3
    """)
    List<FiltradoSocioPlanDTO> filtradoSocioPlan();

//    Lista de socios activos
    List<Socio> findAllByEstadoTrue();

}
