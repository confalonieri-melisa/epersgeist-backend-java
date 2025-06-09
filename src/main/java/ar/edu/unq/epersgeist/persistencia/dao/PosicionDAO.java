package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.persistencia.PosicionDTO;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PosicionDAO extends MongoRepository<PosicionDTO, String> {

    void deleteByIdSQLAndEntidad(Long idSQL, String entidad);
}
