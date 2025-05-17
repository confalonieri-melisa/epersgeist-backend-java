package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface UbicacionNeoDAO extends Neo4jRepository<UbicacionNeo, Long> {

    @Query("""
           MATCH(origen:Ubicacion {id: $idOrigen})
           MATCH(destino:Ubicacion {id: $idDestino})
           CREATE(origen)-[:CONECTADA_A]->(destino))
    """)
    void conectar(@Param("idOrigen") Long idOrigen, @Param("idDestino") Long idDestino);

}
