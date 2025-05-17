package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.exception.EliminarUbicacionException;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UbicacionServiceImpl implements UbicacionService {

    private final UbicacionRepository ubicacionRepository;
    private final MediumDAO mediumDAO;
    private final EspirituRepository espirituRepository;

    public UbicacionServiceImpl(UbicacionRepository ubicacionRepository, MediumDAO mediumDAO, EspirituRepository espirituRepository) {
        this.ubicacionRepository = ubicacionRepository;
        this.mediumDAO = mediumDAO;
        this.espirituRepository = espirituRepository;
    }

    @Override
    public Ubicacion crear(Ubicacion ubicacion) {
       return ubicacionRepository.crear(ubicacion);
    }

    @Override
    public Optional<Ubicacion> recuperar(Long ubicacionId) {
        return ubicacionRepository.recuperar(ubicacionId);
    }

    @Override
    public List<Ubicacion> recuperarTodos() {
        return ubicacionRepository.recuperarTodos();
    }

    @Override
    public void actualizar(Ubicacion ubicacion) {
        ubicacionRepository.verificarSiExisteUbicacion(ubicacion.getId());
        ubicacionRepository.actualizar(ubicacion);
    }

    @Override
    public void eliminar(Ubicacion ubicacion) {
        var id = ubicacion.getId();
        ubicacionRepository.verificarSiExisteUbicacion(id);
        if (!espirituRepository.espiritusEn(id).isEmpty()) {
            throw new EliminarUbicacionException("espiritu");
        }
        if (!mediumDAO.mediumsEn(id).isEmpty()) {
            throw new EliminarUbicacionException("medium");
        }
        ubicacionRepository.eliminar(ubicacion);
    }

    @Override
    public List<Medium> mediumsSinEspiritusEn(Long ubicacionId) {
        ubicacionRepository.verificarSiExisteUbicacion(ubicacionId);
        return mediumDAO.mediumsSinEspiritusEn(ubicacionId);
    }

    @Override
    public List<Espiritu> espiritusEn(Long ubicacionId) {
        ubicacionRepository.verificarSiExisteUbicacion(ubicacionId);
        return espirituRepository.espiritusEn(ubicacionId);
    }
}