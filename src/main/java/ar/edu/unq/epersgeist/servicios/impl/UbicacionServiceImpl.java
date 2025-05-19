package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.exception.MismoIdException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.exception.UmbralDeEnergiaNoPermitidoException;
import ar.edu.unq.epersgeist.exception.UbicacionesNoConectadasException;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.exception.EliminarUbicacionException;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.MediumRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import ar.edu.unq.epersgeist.modelo.ClosenessResult;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class UbicacionServiceImpl implements UbicacionService {

    private final UbicacionRepository ubicacionRepository;
    private final MediumRepository mediumRepository;
    private final EspirituRepository espirituRepository;

    public UbicacionServiceImpl(UbicacionRepository ubicacionRepository, MediumRepository mediumRepository, EspirituRepository espirituRepository) {
        this.ubicacionRepository = ubicacionRepository;
        this.mediumRepository = mediumRepository;
        this.espirituRepository = espirituRepository;
    }

    @Override
    public Ubicacion crear(Ubicacion ubicacion) {
        ubicacionRepository.verificarNombreValido(ubicacion.getNombre());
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
        if (!mediumRepository.mediumsEn(id).isEmpty()) {
            throw new EliminarUbicacionException("medium");
        }
        ubicacionRepository.eliminar(ubicacion);
    }

    @Override
    public List<Medium> mediumsSinEspiritusEn(Long ubicacionId) {
        ubicacionRepository.verificarSiExisteUbicacion(ubicacionId);
        return mediumRepository.mediumsSinEspiritusEn(ubicacionId);
    }

    @Override
    public List<Espiritu> espiritusEn(Long ubicacionId) {
        ubicacionRepository.verificarSiExisteUbicacion(ubicacionId);
        return espirituRepository.espiritusEn(ubicacionId);
    }

    @Override
    public void conectar(Long idOrigen, Long idDestino) {
        if(idOrigen.equals(idDestino)) {
            throw new MismoIdException();
        }

        ubicacionRepository.verificarSiExisteUbicacion(idOrigen);
        ubicacionRepository.verificarSiExisteUbicacion(idDestino);

        ubicacionRepository.conectar(idOrigen, idDestino);
    }

    @Override
    public boolean estanConectadas(Long idOrigen, Long idDestino) {
        ubicacionRepository.verificarSiExisteUbicacion(idOrigen);
        ubicacionRepository.verificarSiExisteUbicacion(idDestino);

        return ubicacionRepository.estanConectadas(idOrigen, idDestino);
    }

    @Override
    public List<Ubicacion> ubicacionesSobrecargadas(int umbralDeEnergia) {
        if (umbralDeEnergia < 0 || umbralDeEnergia > 100) {
            throw new UmbralDeEnergiaNoPermitidoException();
        }
        return ubicacionRepository.ubicacionesSobrecargadas(umbralDeEnergia);
    }

    public List<Ubicacion> caminoMasCorto(Long idOrigen, Long idDestino) {
        ubicacionRepository.verificarSiExisteUbicacion(idOrigen);
        ubicacionRepository.verificarSiExisteUbicacion(idDestino);

        List<Ubicacion> camino = ubicacionRepository.caminoMasCorto(idOrigen, idDestino);

        if(camino.isEmpty()) {
            throw new UbicacionesNoConectadasException();
        }

        return camino;
    }

    @Override
    public List<ClosenessResult> closenessOf(List<Long> ids) {
        ubicacionRepository.verificarSiExistenUbicaciones(ids);

        var ubicacionCloseness = ubicacionRepository.closenessOf(ids);
        return ubicacionCloseness.stream()
                .map(p -> new ClosenessResult(p.getFirst(), p.getSecond()))
                .collect(Collectors.toList());
    }
}