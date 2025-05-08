package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.exception.EliminarUbicacionException;
import ar.edu.unq.epersgeist.exception.NombreDeUbicacionRepetidoException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionDAO;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UbicacionServiceImpl implements UbicacionService {

    private final UbicacionDAO ubicacionDAO;
    private final MediumDAO mediumDAO;
    private final EspirituDAO espirituDAO;

    public UbicacionServiceImpl(UbicacionDAO ubicacionDAO, MediumDAO mediumDAO, EspirituDAO espirituDAO) {
        this.ubicacionDAO = ubicacionDAO;
        this.mediumDAO = mediumDAO;
        this.espirituDAO = espirituDAO;
    }

    @Override
    public Ubicacion crear(Ubicacion ubicacion) {
       if (ubicacionDAO.findByNombre(ubicacion.getNombre()) != null) {
           throw new NombreDeUbicacionRepetidoException(ubicacion.getNombre());
       }
       return ubicacionDAO.save(ubicacion);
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
        if (ubicacion.getId() == null) {
            throw new UbicacionNoEncontradaException();
        }
        this.ubicacionDAO.save(ubicacion);
    }

    @Override
    public void eliminar(Ubicacion ubicacion) {
        var id = ubicacion.getId();
        if(ubicacion.getId() == null) {
            throw new UbicacionNoEncontradaException();
        }
        if (!espirituDAO.espiritusEn(id).isEmpty()) {
            throw new EliminarUbicacionException("espiritu");
        }
        if (!mediumDAO.mediumsEn(id).isEmpty()) {
            throw new EliminarUbicacionException("medium");
        }
        ubicacionDAO.softDelete(ubicacion.getId());
    }

    @Override
    public List<Medium> mediumsSinEspiritusEn(Long ubicacionId) {
        if(!ubicacionDAO.existsById(ubicacionId)) {
            throw new UbicacionNoEncontradaException();
        }
        return mediumDAO.mediumsSinEspiritusEn(ubicacionId);
    }

    @Override
    public List<Espiritu> espiritusEn(Long ubicacionId) {
        if(!ubicacionDAO.existsById(ubicacionId)) {
            throw new UbicacionNoEncontradaException();
        }
        return espirituDAO.espiritusEn(ubicacionId);
    }
}