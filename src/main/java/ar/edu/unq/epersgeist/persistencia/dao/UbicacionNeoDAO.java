package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.ClosenessDTO;
import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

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
            WITH origen, length(p) AS dist
            WHERE dist IS NOT NULL
            
            WITH origen, sum(dist) AS totalDist
            RETURN origen AS ubiNeo, 1.0 / totalDist AS closeness
            """)
    List<ClosenessDTO> closenessOf(@Param("ids") List<Long> ids);

    @Query ("""
            UNWIND range($id, $id+100) AS x
			MERGE (a:Ubicacion {nombre: 'Ubicacion n° ' + toString(x)})
			SET a.flujoDeEnergia = 50,
				a.idSQL = x
            """)
    void cargar100Ubicaciones(@Param("id") Long id);
    
}
