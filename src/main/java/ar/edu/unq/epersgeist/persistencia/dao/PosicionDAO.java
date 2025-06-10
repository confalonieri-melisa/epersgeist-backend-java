package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Entidad;
import ar.edu.unq.epersgeist.persistencia.PosicionDTO;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface PosicionDAO extends MongoRepository<PosicionDTO, String> {
    Optional<PosicionDTO> findByIdSQLAndEntidad(Long idSQL, Entidad entidad);
    void deleteByIdSQLAndEntidad(Long idSQL, Entidad entidad);
    void deleteAll();
}
