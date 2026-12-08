package es.safareyes.gimnasio.repositorios;

import es.safareyes.gimnasio.dtos.FiltradoSocioPlanDTO;
import es.safareyes.gimnasio.modelos.Socio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ISocioRepository extends JpaRepository<Socio, Integer> {

    Optional<Socio> findByUsuario_Id(Integer usuarioId);

//    Los Optional sirven para manejar casos en los que el resultado de una consulta puede ser nulo
//    Cuando vas al servicio debes controlarlo con el .OrElseThrow


    //    Consulta para buscar socios por DNI
//    Preguntarle a Luis si hace falta sacar un resultado único como Lista o usar Optional
    List<Socio> findByDniIgnoreCase(String dni);

    List<Socio> findAll();

    //    Lo escribo como UsuarioNombre porque es una relacion de la tabla ya que el nombre esta en usuario y no en socio
    List<Socio> findByUsuarioNombreContaining(String usuarioNombre);

    //    Listado paginado de socios con filtros opcionales (RF - 02)
    @Query(
            value = """
                    SELECT s
                    FROM Socio s
                    LEFT JOIN s.usuario u
                    LEFT JOIN s.plan p
                    WHERE (CAST(:dni AS String) IS NULL OR UPPER(s.dni) = UPPER(CAST(:dni AS String)))
                      AND (CAST(:matricula AS String) IS NULL OR s.matricula = :matricula)
                      AND (CAST(:estado AS Boolean) IS NULL OR s.estado = :estado)
                      AND (CAST(:idPlan AS Integer) IS NULL OR p.id = :idPlan)
                      AND (CAST(:nombreUsuario AS String) IS NULL
                           OR LOWER(u.nombre) LIKE LOWER(CONCAT('%', CAST(:nombreUsuario AS String), '%')))
                      AND (CAST(:fechaAltaInicio AS LocalDateTime) IS NULL OR s.fechaAlta >= :fechaAltaInicio)
                      AND (CAST(:fechaAltaFin AS LocalDateTime) IS NULL OR s.fechaAlta < :fechaAltaFin)
                    """,
            countQuery = """
                    SELECT COUNT(s)
                    FROM Socio s
                    LEFT JOIN s.usuario u
                    LEFT JOIN s.plan p
                    WHERE (CAST(:dni AS String) IS NULL OR UPPER(s.dni) = UPPER(CAST(:dni AS String)))
                      AND (CAST(:matricula AS String) IS NULL OR s.matricula = :matricula)
                      AND (CAST(:estado AS Boolean) IS NULL OR s.estado = :estado)
                      AND (CAST(:idPlan AS Integer) IS NULL OR p.id = :idPlan)
                      AND (CAST(:nombreUsuario AS String) IS NULL
                           OR LOWER(u.nombre) LIKE LOWER(CONCAT('%', CAST(:nombreUsuario AS String), '%')))
                      AND (CAST(:fechaAltaInicio AS LocalDateTime) IS NULL OR s.fechaAlta >= :fechaAltaInicio)
                      AND (CAST(:fechaAltaFin AS LocalDateTime) IS NULL OR s.fechaAlta < :fechaAltaFin)
                    """
    )
    Page<Socio> filtroSocios(
            @Param("dni") String dni,
            @Param("matricula") String matricula,
            @Param("estado") Boolean estado,
            @Param("idPlan") Integer idPlan,
            @Param("nombreUsuario") String nombreUsuario,
            @Param("fechaAltaInicio") LocalDateTime fechaAltaInicio,
            @Param("fechaAltaFin") LocalDateTime fechaAltaFin,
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
