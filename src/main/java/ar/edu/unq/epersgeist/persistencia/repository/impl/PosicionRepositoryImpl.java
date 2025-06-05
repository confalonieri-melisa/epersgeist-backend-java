package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.persistencia.PosicionDTO;
import ar.edu.unq.epersgeist.persistencia.dao.PosicionDAO;
import ar.edu.unq.epersgeist.persistencia.repository.PosicionRepository;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Repository;

@Repository
public class PosicionRepositoryImpl implements PosicionRepository {
    private PosicionDAO posicionDAO;

    public PosicionRepositoryImpl(PosicionDAO posicionDAO) {
        this.posicionDAO = posicionDAO;
    }

    @Override
    public void guardar(Long idSQL, String entidad, GeoJsonPoint coordenada) {
        PosicionDTO posicion = PosicionDTO.builder().idSQL(idSQL).entidad(entidad).coordenada(coordenada).build();
        posicionDAO.save(posicion);
    }

    @Override
    public void eliminar(Long idSQL, String entidad) {
        posicionDAO.deleteByIdSQLAndEntidad(idSQL, entidad);
    }
}
