package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.modelo.Coordenada;
import ar.edu.unq.epersgeist.modelo.Entidad;
import ar.edu.unq.epersgeist.persistencia.PosicionDTO;
import ar.edu.unq.epersgeist.persistencia.dao.PosicionDAO;
import ar.edu.unq.epersgeist.persistencia.mapper.GeoMapper;
import ar.edu.unq.epersgeist.persistencia.repository.PosicionRepository;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PosicionRepositoryImpl implements PosicionRepository {
    private final PosicionDAO posicionDAO;
    private final GeoMapper geoMapper;


    public PosicionRepositoryImpl(PosicionDAO posicionDAO, GeoMapper geoMapper) {
        this.posicionDAO = posicionDAO;
        this.geoMapper = geoMapper;
    }

    @Override
    public void guardar(Long idSQL, Entidad entidad, Coordenada coordenada) {
        GeoJsonPoint point = geoMapper.toPoint(coordenada);
        PosicionDTO posicion = PosicionDTO.builder().idSQL(idSQL).entidad(entidad).coordenada(point).build();
        posicionDAO.save(posicion);
    }

    @Override
    public void eliminar(Long idSQL, Entidad entidad) {
        posicionDAO.deleteByIdSQLAndEntidad(idSQL, entidad);
    }

    @Override
    public Optional<PosicionDTO> recuperar(Long idSQL, Entidad entidad) {
        return posicionDAO.findByIdSQLAndEntidad(idSQL, entidad);
    }

}
