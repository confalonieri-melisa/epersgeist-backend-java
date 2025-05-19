package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UbicacionNeoDAO extends Neo4jRepository<UbicacionNeo, Long> {

    @Query("""
           MATCH(origen:Ubicacion {idSQL: $idOrigen})
           MATCH(destino:Ubicacion {idSQL: $idDestino})
           MERGE(origen)-[:CONECTADA_A]->(destino)
    """)
    void conectar(@Param("idOrigen") Long idOrigen, @Param("idDestino") Long idDestino);

    @Query("""
           MATCH (u:Ubicacion {idSQL: $id})
           DETACH DELETE u
           """)
    void deleteById(Long id);

    @Query("""
           MATCH (u:Ubicacion)
           DETACH DELETE u
           """)
    void deleteAllHard();

    @Query("""
        MATCH (origen:Ubicacion {idSQL: $idOrigen}), (destino:Ubicacion {idSQL: $idDestino})
        RETURN EXISTS { MATCH (origen)-[:CONECTADA_A]->(destino) }
    """)
    boolean estanConectadas(@Param("idOrigen") Long idOrigen, @Param("idDestino") Long idDestino);

    @Query("""
            MATCH (u:Ubicacion)
            WHERE u.flujoDeEnergia > $umbralDeEnergia
            RETURN u.idSQL
            """)
    List<Long> ubicacionesSobrecargadas(int umbralDeEnergia);

}
