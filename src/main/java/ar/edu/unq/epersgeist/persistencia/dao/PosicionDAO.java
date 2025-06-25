package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Entidad;
import ar.edu.unq.epersgeist.persistencia.dto.PosicionDTO;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PosicionDAO extends MongoRepository<PosicionDTO, String> {

    Optional<PosicionDTO> findByIdSQLAndEntidad(Long idSQL, Entidad entidad);

    void deleteByIdSQLAndEntidad(Long idSQL, Entidad entidad);

    void deleteAll();

    List<PosicionDTO> findAllByEntidad(Entidad entidad);

    @Aggregation(pipeline = {
            "{ $geoNear: { " +
                    "near: ?0, " +
                    "distanceField: 'distancia', " +
                    "spherical: true, " +
                    "distanceMultiplier: 0.001" +
                    "} }",
            "{ $match: { idSQL: ?1, entidad: ?2 } }",
            "{ $project: { _id: 0, distancia: 1 } }"
    })
    Double calcularDistancia(GeoJsonPoint origen, Long idEntidad, Entidad entidad);
  
    @Query(" {'idSQL': { $in: ?0 }, entidad: ?1 }")
    List<PosicionDTO> findAllByIdSQLAndEntidad(List<Long> ids, Entidad entidad);
}