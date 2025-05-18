package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.NombreDeUbicacionRepetidoException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionDAO;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionNeoDAO;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UbicacionRepositoryImpl implements UbicacionRepository {

    private final UbicacionDAO ubicacionDAO;
    private final UbicacionNeoDAO ubicacionNeoDAO;

    public UbicacionRepositoryImpl(UbicacionDAO ubicacionDAO, UbicacionNeoDAO ubicacionNeoDAO) {
        this.ubicacionDAO = ubicacionDAO;
        this.ubicacionNeoDAO = ubicacionNeoDAO;
    }

    @Override
    public Ubicacion crear(Ubicacion ubicacion) {
        if (ubicacionDAO.findByNombre(ubicacion.getNombre()) != null) {
            throw new NombreDeUbicacionRepetidoException(ubicacion.getNombre());
        }
        var persistida = ubicacionDAO.save(ubicacion);
        ubicacionNeoDAO.save(new UbicacionNeo(persistida.getId(), persistida.getNombre(), persistida.getFlujoDeEnergia()));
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
        ubicacionDAO.save(ubicacion);
    }

    @Override
    public void eliminar(Ubicacion ubicacion) {
        ubicacionDAO.softDelete(ubicacion.getId());
    }

    @Override
    public void verificarSiExisteUbicacion(Long id) {
        if (id == null || !ubicacionDAO.existsById(id)) {
            throw new UbicacionNoEncontradaException();
        }
    }

    @Override
    public void conectar(Long idOrigen, Long idDestino) {
        ubicacionNeoDAO.conectar(idOrigen, idDestino);
    }
}
