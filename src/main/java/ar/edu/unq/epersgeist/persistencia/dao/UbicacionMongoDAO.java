package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.UbicacionMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UbicacionMongoDAO extends MongoRepository<UbicacionMongo, Long> {

    Optional<UbicacionMongo> findByIdSQL(Long idSQL);

    void deleteByIdSQL(Long idSQL);
}
