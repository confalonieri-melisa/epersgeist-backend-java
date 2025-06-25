package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.CoordenadaFueraDeUbicacionException;
import ar.edu.unq.epersgeist.exception.NombreDeUbicacionRepetidoException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.estadistica.ClosenessResult;
import ar.edu.unq.epersgeist.modelo.estadistica.DegreeResult;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.*;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionDAO;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionMongoDAO;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionNeoDAO;
import ar.edu.unq.epersgeist.persistencia.dto.ClosenessDTO;
import ar.edu.unq.epersgeist.persistencia.dto.ConexionesNeoDTO;
import ar.edu.unq.epersgeist.persistencia.dto.DegreeDTO;
import ar.edu.unq.epersgeist.persistencia.mapper.GeoMapper;
import ar.edu.unq.epersgeist.persistencia.mapper.UbicacionMapper;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class UbicacionRepositoryImpl implements UbicacionRepository {

    private final UbicacionMapper mapper;
    private final UbicacionDAO ubicacionDAO;
    private final UbicacionNeoDAO ubicacionNeoDAO;
    private final UbicacionMongoDAO ubicacionMongoDAO;
    private final GeoMapper geoMapper;

    public UbicacionRepositoryImpl(UbicacionMapper mapper, UbicacionDAO ubicacionDAO, UbicacionNeoDAO ubicacionNeoDAO, UbicacionMongoDAO ubicacionMongoDAO, GeoMapper geoMapper) {
        this.mapper = mapper;
        this.ubicacionDAO = ubicacionDAO;
        this.ubicacionNeoDAO = ubicacionNeoDAO;
        this.ubicacionMongoDAO = ubicacionMongoDAO;
        this.geoMapper = geoMapper;
    }

    @Override
    public Ubicacion crear(Ubicacion ubicacion) {
        var persistida = ubicacionDAO.save(ubicacion);

        UbicacionNeo neo = mapper.toNeo(ubicacion, persistida.getId());
        ubicacionNeoDAO.save(neo);

        GeoJsonPolygon coordenadas = geoMapper.toPolygon(ubicacion.getCoordenadas());
        UbicacionMongo mongo = mapper.toMongo(ubicacion, persistida.getId(), coordenadas);
        ubicacionMongoDAO.save(mongo);

        return persistida;
    }

    @Override
    public Optional<Ubicacion> recuperar(Long ubicacionId) {
        return ubicacionDAO.findById(ubicacionId)
                .map(ubicacion -> {
                    var coordenadas = ubicacionMongoDAO.findByIdSQL(ubicacionId).get().getCoordenadas();
                    ubicacion.setCoordenadas(geoMapper.fromPolygon(coordenadas));
                    return ubicacion;
                });
    }

    @Override
    public List<Ubicacion> recuperarTodos() {
        return ubicacionDAO.ubicacionesOrdenadas();
    }

    @Override
    public void actualizar(Ubicacion ubicacion) {
        var actualizada = ubicacionDAO.save(ubicacion);

        UbicacionNeo neo = mapper.toNeo(actualizada, actualizada.getId());
        ubicacionNeoDAO.save(neo);

        UbicacionMongo mongo = ubicacionMongoDAO.findByIdSQL(actualizada.getId()).get();
        mongo.setNombre(ubicacion.getNombre()); // es el unico campo que importa si cambia
        ubicacionMongoDAO.save(mongo);
    }

    @Override
    public void eliminar(Ubicacion ubicacion) {
        ubicacionDAO.softDelete(ubicacion.getId());
        ubicacionNeoDAO.deleteById(ubicacion.getId());
        ubicacionMongoDAO.deleteByIdSQL(ubicacion.getId());
    }

    @Override
    public void verificarSiExisteUbicacion(Long id) {
        if (id == null || !ubicacionDAO.existsById(id)) {
            throw new UbicacionNoEncontradaException();
        }
    }

    @Override
    public void verificarSiExistenUbicaciones(List<Long> ids) {
        ids.forEach(this::verificarSiExisteUbicacion);
    }

    @Override
    public void verificarNombreValido(String nombre){
        if (ubicacionDAO.findByNombre(nombre) != null) {
            throw new NombreDeUbicacionRepetidoException(nombre);
        }
    }

    @Override
    public void conectar(Long idOrigen, Long idDestino) {
        ubicacionNeoDAO.conectar(idOrigen, idDestino);
    }

    @Override
    public boolean estanConectadas(Long idOrigen, Long idDestino) {
        return ubicacionNeoDAO.estanConectadas(idOrigen, idDestino);
    }

    @Override
    public List<Ubicacion> ubicacionesSobrecargadas(int umbralDeEnergia){
        var ubicacionesIDs = ubicacionNeoDAO.ubicacionesSobrecargadas(umbralDeEnergia);
        return ubicacionesIDs.stream()
                .map(ubicacionDAO::findById)
                .flatMap(Optional::stream)
                .toList();
    }
    
    @Override
    public List<Ubicacion> caminoMasCorto(Long idOrigen, Long idDestino) {
        List<Long> idsCamino = ubicacionNeoDAO.caminoMasCorto(idOrigen, idDestino);

        return idsCamino.stream()
                .map(id -> ubicacionDAO.findById(id).get())
                .collect(Collectors.toList());
    }

    @Override
    public List<ClosenessResult> closenessOf(List<Long> ids) {
        List<ClosenessDTO> ubiCloseness = ubicacionNeoDAO.closenessOf(ids);

        return ubiCloseness.stream()
                .map(dto -> new ClosenessResult(ubicacionDAO.findById(dto.getIdSQL()).get(), dto.closeness()))
                .collect(Collectors.toList());
    }

    @Override
    public List<DegreeResult> degreeOf(List<Long> ids) {
        List<DegreeDTO> ubiDegree = ubicacionNeoDAO.degreeOf(ids);

        return ubiDegree.stream()
                .map(dto -> new DegreeResult(ubicacionDAO.findById(dto.getIdSQL()).get(), dto.degree()))
                .collect(Collectors.toList());
    }

    @Override
    public void verificarCoordenadaEnUbicacion(Coordenada coordenada, Ubicacion ubicacion) {
        GeoJsonPoint point = geoMapper.toPoint(coordenada);
        if(ubicacionMongoDAO.buscarUbicacionConCoordenada(ubicacion.getId(), point).isEmpty()) {
            throw new CoordenadaFueraDeUbicacionException(ubicacion.getNombre());
        }
    }

    @Override
    public Optional<Ubicacion> recuperarPorCoordenada(Coordenada coordDestino) {
        GeoJsonPoint pointDestino = geoMapper.toPoint(coordDestino);
        Optional<UbicacionMongo> ubicacionMongo = ubicacionMongoDAO.findByCoordenada(pointDestino);

        return ubicacionMongo.flatMap(u -> ubicacionDAO.findById(u.getIdSQL()));
    }

    @Override
    public List<Ubicacion> recuperarParaSnapshotSQL() {
        return ubicacionDAO.recuperarParaSnapshot();
    }

    @Override
    public List<ConexionesNeoDTO> recuperarParaSnapshotNeo() {
        return ubicacionNeoDAO.recuperarParaSnapshot();
    }

    @Override
    public List<UbicacionMongo> recuperarParaSnapshotMongo() {
        return ubicacionMongoDAO.findAll();
    }
}