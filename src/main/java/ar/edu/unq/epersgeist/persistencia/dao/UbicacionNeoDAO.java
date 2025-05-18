package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface UbicacionNeoDAO extends Neo4jRepository<UbicacionNeo, Long> {

    @Query("""
           MATCH(origen:Ubicacion {idSQL: $idOrigen})
           MATCH(destino:Ubicacion {idSQL: $idDestino})
           MERGE(origen)-[:CONECTADA_A]->(destino)
    """)
    void conectar(@Param("idOrigen") Long idOrigen, @Param("idDestino") Long idDestino);

    @Query("""
           MATCH (u:UbicacionNeo {idSQL: $id})
           DETACH DELETE u
           """)
    void deleteById(Long id);

    @Query("""
           MATCH (u)
           DETACH DELETE u
           """)
    void deleteAllHard();

}
