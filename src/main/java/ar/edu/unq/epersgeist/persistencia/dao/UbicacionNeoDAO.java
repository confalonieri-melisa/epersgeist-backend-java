package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.dto.ClosenessDTO;
import ar.edu.unq.epersgeist.persistencia.dto.ConexionesNeoDTO;
import ar.edu.unq.epersgeist.persistencia.dto.DegreeDTO;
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
    void deleteById(@Param("id") Long id);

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

    @Query("""
            MATCH (origen:Ubicacion {idSQL: $idOrigen})
            MATCH (destino:Ubicacion {idSQL: $idDestino})
            MATCH camino = SHORTEST 1 (origen)-[:CONECTADA_A*..]->(destino)
            UNWIND nodes(camino) AS nodo
            RETURN nodo.idSQL
            """)
    List<Long> caminoMasCorto(@Param("idOrigen") Long idOrigen, @Param("idDestino") Long idDestino);

    @Query (""" 
            UNWIND $ids AS idOrigen
            MATCH (origen:Ubicacion {idSQL: idOrigen}), (destino:Ubicacion)
            WHERE origen <> destino
            
            OPTIONAL MATCH p = SHORTEST 1 (origen)-[:CONECTADA_A*..]->(destino)
            WITH origen, collect(length(p)) AS distancias
            
            WITH origen,
                 [d IN distancias WHERE d IS NOT NULL] AS distanciasValidas
            
            WITH origen,
                CASE WHEN isEmpty(distanciasValidas)
                THEN 0.0 ELSE 1.0 / reduce(suma = 0, d IN distanciasValidas | suma + d)
                END AS closeness
            RETURN origen AS ubiNeo, closeness
            """)
    List<ClosenessDTO> closenessOf(@Param("ids") List<Long> ids);

    @Query (""" 
            MATCH (total:Ubicacion)
            WITH count(total) AS totalNodos
            
            UNWIND $ids AS idOrigen
            MATCH (origen:Ubicacion {idSQL: idOrigen})
            OPTIONAL MATCH (origen)-[:CONECTADA_A]->(destino:Ubicacion)
            WITH origen, count(destino) AS grado, totalNodos
            
            WITH origen, grado, totalNodos,
               CASE WHEN totalNodos <= 1 THEN 0.0 ELSE (grado / (totalNodos - 1.0))
               END AS degree
            RETURN origen AS ubiNeo, degree
            """)
    List<DegreeDTO> degreeOf(@Param("ids") List<Long> ids);

    @Query("""
           MATCH(ubi: Ubicacion)
           OPTIONAL MATCH (ubi)-[:CONECTADA_A]->(con:Ubicacion)
           RETURN ubi, collect(con.idSQL) AS conexiones
           """)
    List<ConexionesNeoDTO> recuperarParaSnapshot();
}