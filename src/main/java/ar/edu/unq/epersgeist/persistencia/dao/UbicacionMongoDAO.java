package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.UbicacionMongo;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.Optional;

public interface UbicacionMongoDAO extends MongoRepository<UbicacionMongo, Long> {

    Optional<UbicacionMongo> findByIdSQL(Long idSQL);

    void deleteByIdSQL(Long idSQL);

    @Query("{ idSQL: ?0, coordenadas: {$geoIntersects: {$geometry: ?1 }} }")
    Optional<UbicacionMongo> buscarUbicacionConCoordenada(Long idSQL, GeoJsonPoint coordenada);

    void deleteAll();

    @Query("{ coordenadas: { $geoIntersects: { $geometry: ?0 } } }")
    Optional<UbicacionMongo> findByCoordenada(GeoJsonPoint pointDestino);
}
