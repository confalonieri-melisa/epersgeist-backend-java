package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.snapshot.Snapshot;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface SnapshotDAO extends MongoRepository<Snapshot, String> {

    void deleteAll();

    @Aggregation(pipeline = {
            "{ $match: { fecha: ?0 } }",
            "{ $sort: { _id: -1}}",
            "{ $limit: 1 }"
    })
    Optional<Snapshot> findByFecha(LocalDate fecha);
}
