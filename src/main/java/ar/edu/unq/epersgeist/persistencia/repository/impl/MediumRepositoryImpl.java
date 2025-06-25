package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.MediumNoEncontradoException;
import ar.edu.unq.epersgeist.exception.UbicacionLejanaException;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.Entidad;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.persistencia.dto.PosicionDTO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.PosicionDAO;
import ar.edu.unq.epersgeist.persistencia.mapper.GeoMapper;
import ar.edu.unq.epersgeist.persistencia.repository.MediumRepository;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MediumRepositoryImpl implements MediumRepository {

    private final MediumDAO mediumDAO;
    private final PosicionDAO posicionDAO;
    private final GeoMapper geoMapper;

    public MediumRepositoryImpl(MediumDAO mediumDAO, PosicionDAO posicionDAO, GeoMapper geoMapper) {
        this.mediumDAO = mediumDAO;
        this.posicionDAO = posicionDAO;
        this.geoMapper = geoMapper;
    }

    @Override
    public Medium crear(Medium medium) {
        var persistido = mediumDAO.save(medium);
        persistido.setCoordenada(medium.getCoordenada());

        GeoJsonPoint point = geoMapper.toPoint(medium.getCoordenada());
        PosicionDTO posicion = PosicionDTO.builder().idSQL(persistido.getId()).entidad(Entidad.MEDIUM).coordenada(point).build();
        posicionDAO.save(posicion);
        return persistido;
    }

    @Override
    public Optional<Medium> recuperar(Long mediumId) {
        return mediumDAO.findById(mediumId)
                .map(medium -> {
                    PosicionDTO posicion = posicionDAO.findByIdSQLAndEntidad(mediumId, Entidad.MEDIUM).get();
                    Coordenada coordenada = geoMapper.fromPoint(posicion.getCoordenada());
                    medium.setCoordenada(coordenada);
                    return medium;
                });
    }

    @Override
    public List<Medium> recuperarTodos() {
        return mediumDAO.mediumsOrdenados();
    }

    @Override
    public void actualizar(Medium medium) {
        mediumDAO.save(medium);
        GeoJsonPoint point = geoMapper.toPoint(medium.getCoordenada());

        PosicionDTO posicion = posicionDAO.findByIdSQLAndEntidad(medium.getId(), Entidad.MEDIUM).get();
        posicion.setCoordenada(point);
        posicionDAO.save(posicion);
    }

    @Override
    public void actualizarPosicion(Medium medium) {
        mediumDAO.save(medium);
        GeoJsonPoint point = geoMapper.toPoint(medium.getCoordenada());

        PosicionDTO posicion = posicionDAO.findByIdSQLAndEntidad(medium.getId(), Entidad.MEDIUM).get();
        posicion.setCoordenada(point);
        posicionDAO.save(posicion);
    }

    @Override
    public void eliminar(Medium medium) {
        mediumDAO.softDelete(medium.getId());
        posicionDAO.deleteByIdSQLAndEntidad(medium.getId(), Entidad.MEDIUM);
    }

    @Override
    public void verificarSiExisteMedium(Long id) {
        if (id == null || !mediumDAO.existsById(id)) {
            throw new MediumNoEncontradoException();
        }
    }

    @Override
    public List<Medium> mediumsEn(Long ubicacionId) {
        return mediumDAO.mediumsEn(ubicacionId);
    }

    @Override
    public List<Medium> mediumsSinEspiritusEn(Long ubicacionId) {
        return mediumDAO.mediumsSinEspiritusEn(ubicacionId);
    }

    @Override
    public Double distanciaEntreMediumYEspiritu(Long mediumId, Long espirituId) {
        var posMedium = posicionDAO.findByIdSQLAndEntidad(mediumId, Entidad.MEDIUM)
                .orElseThrow(MediumNoEncontradoException::new);

        return(posicionDAO.calcularDistancia(posMedium.getCoordenada(), espirituId, Entidad.ESPIRITU));
    }

    @Override
    public void verificarQuePuedeMoverA(Medium medium, Coordenada coordDestino) {
        GeoJsonPoint destino = geoMapper.toPoint(coordDestino);
        double distancia = posicionDAO.calcularDistancia(destino, medium.getId(), Entidad.MEDIUM);

        if (distancia > 30.0) {
            throw new UbicacionLejanaException(medium.getCoordenada().toString(), coordDestino.toString());
        }
    }

    @Override
    public List<Medium> recuperarParaSnapshotSQL() {
        return mediumDAO.recuperarParaSnapshot();
    }

    @Override
    public List<PosicionDTO> recuperarParaSnapshotMongo() {
        return posicionDAO.findAllByEntidad(Entidad.MEDIUM);
    }
}