package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.dtos.FiltradoSocioPlanDTO;
import es.safareyes.gimnasio.modelos.Socio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
    @Query(
            value = """
                    SELECT s.* FROM socio s
                    WHERE (:dni IS NULL OR s.dni = :dni)
                      AND (:matricula IS NULL OR s.matricula = :matricula)
                    """,
            countQuery = """
                    SELECT COUNT(*) FROM socio s
                    WHERE (:dni IS NULL OR s.dni = :dni)
                      AND (:matricula IS NULL OR s.matricula = :matricula)
                    """,
            nativeQuery = true
    )
    Page<Socio> filtroSocios(
            @Param("dni") String dni,
            @Param("matricula") String matricula,
            Pageable pageable
    );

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
