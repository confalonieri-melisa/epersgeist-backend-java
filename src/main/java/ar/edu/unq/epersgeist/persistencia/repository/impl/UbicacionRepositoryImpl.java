package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.NombreDeUbicacionRepetidoException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.ClosenessResult;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.ClosenessDTO;
import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionDAO;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionNeoDAO;
import ar.edu.unq.epersgeist.persistencia.mapper.UbicacionMapper;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class UbicacionRepositoryImpl implements UbicacionRepository {

    private final UbicacionMapper mapper;
    private final UbicacionDAO ubicacionDAO;
    private final UbicacionNeoDAO ubicacionNeoDAO;

    public UbicacionRepositoryImpl(UbicacionMapper mapper, UbicacionDAO ubicacionDAO, UbicacionNeoDAO ubicacionNeoDAO) {
        this.mapper = mapper;
        this.ubicacionDAO = ubicacionDAO;
        this.ubicacionNeoDAO = ubicacionNeoDAO;
    }

    @Override
    public Ubicacion crear(Ubicacion ubicacion) {
        var persistida = ubicacionDAO.save(ubicacion);

        UbicacionNeo neo = mapper.toNeo(ubicacion, persistida.getId());
        ubicacionNeoDAO.save(neo);

        return persistida;
    }

    @Override
    public Optional<Ubicacion> recuperar(Long ubicacionId) {
        return ubicacionDAO.findById(ubicacionId);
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
    }

    @Override
    public void eliminar(Ubicacion ubicacion) {
        ubicacionDAO.softDelete(ubicacion.getId());
        ubicacionNeoDAO.deleteById(ubicacion.getId());
    }

    @Override
    public void verificarSiExisteUbicacion(Long id) {
        if (id == null || !ubicacionDAO.existsById(id)) {
            throw new UbicacionNoEncontradaException();
        }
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
    public List<Ubicacion> caminoMasCorto(Long idOrigen, Long idDestino) {
        List<Long> idsCamino = ubicacionNeoDAO.caminoMasCorto(idOrigen, idDestino);

        return idsCamino.stream()
                .map(id -> ubicacionDAO.findById(id).get())
                .collect(Collectors.toList());
    }

    @Override
    public List<ClosenessResult> closenessOf(List<Long> ids) {
        List<ClosenessDTO> idsCloseness = ubicacionNeoDAO.closenessOf(ids);

        return idsCloseness.stream()
                .map(dto -> new ClosenessResult(ubicacionDAO.findById(dto.idSQL()).get(), dto.closeness()))
                .collect(Collectors.toList());

//        List<ClosenessResult> results = new ArrayList<>();
//        List<Double> closenessList = ubicacionNeoDAO.closenessOf(ids);
//        for (int i = 0; i < ids.size(); i++) {
//            Long id = ids.get(i);
//            Double closeness = closenessList.get(i);
//            Ubicacion ubicacion = ubicacionDAO.findById(id).get();
//            results.add(new ClosenessResult(ubicacion, closeness));
//        }
//        return results;
    }

    @Override
    public void verificarSiExistenUbicaciones(List<Long> ids) {
        ids.forEach(this::verificarSiExisteUbicacion);
    }
}