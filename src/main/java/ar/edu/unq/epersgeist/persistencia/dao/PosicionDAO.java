package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Entidad;
import ar.edu.unq.epersgeist.persistencia.DistanciaDTO;
import ar.edu.unq.epersgeist.persistencia.PosicionDTO;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PosicionDAO extends MongoRepository<PosicionDTO, String> {
    Optional<PosicionDTO> findByIdSQLAndEntidad(Long idSQL, Entidad entidad);
    void deleteByIdSQLAndEntidad(Long idSQL, Entidad entidad);
    void deleteAll();

    @Aggregation(pipeline = {
            "{ $geoNear: { " +
                    "near: ?0, " +
                    "distanceField: 'distancia', " +
                    "spherical: true, " +
                    "distanceMultiplier: 0.001" +
                    "} }",
            "{ $match: { idSQL: ?1, entidad: 'ESPIRITU' } }",
            "{ $project: { _id: 0, distancia: 1 } }"
    })
    Optional<DistanciaDTO> calcularDistancia(GeoJsonPoint origen, Long idDestino);
}
