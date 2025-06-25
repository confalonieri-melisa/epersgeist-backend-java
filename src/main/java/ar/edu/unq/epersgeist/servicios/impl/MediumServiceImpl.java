package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.exception.*;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.MediumRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.servicios.MediumService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MediumServiceImpl implements MediumService {
    private final MediumRepository mediumRepository;
    private final EspirituRepository espirituRepository;
    private final UbicacionRepository ubicacionRepository;

    public MediumServiceImpl(MediumRepository mediumRepository, EspirituRepository espirituRepository,
                             UbicacionRepository ubicacionRepository){
        this.mediumRepository = mediumRepository;
        this.espirituRepository = espirituRepository;
        this.ubicacionRepository = ubicacionRepository;
    }

    @Override
    public Medium crear(Medium medium) {
        ubicacionRepository.verificarCoordenadaEnUbicacion(medium.getCoordenada(), medium.getUbicacion());

        return mediumRepository.crear(medium);
    }

    @Override
    public Optional<Medium> recuperar(Long mediumId) {
        return mediumRepository.recuperar(mediumId);
    }

    @Override
    public List<Medium> recuperarTodos() {
        return mediumRepository.recuperarTodos();
    }

    @Override
    public void actualizar(Medium medium) {
        mediumRepository.verificarSiExisteMedium(medium.getId());
        mediumRepository.actualizar(medium);
    }

    @Override
    public void eliminar(Medium medium) {
        mediumRepository.verificarSiExisteMedium(medium.getId());
        espirituRepository.desvincularEspiritus(medium.getId());
        mediumRepository.eliminar(medium);
    }

    @Override
    public void descansar(Long mediumId) {
        Medium medium = this.mediumRepository.recuperar(mediumId)
                        .orElseThrow(MediumNoEncontradoException::new);
        medium.descansar();
        this.mediumRepository.actualizar(medium);
    }

    @Override
    public Espiritu invocar(Long mediumId, Long espirituId) {
        Medium medium = mediumRepository.recuperar(mediumId)
                .orElseThrow(MediumNoEncontradoException::new);
        Espiritu espiritu = espirituRepository.recuperar(espirituId)
                .orElseThrow(EspirituNoEncontradoException::new);

        Double distancia = mediumRepository.distanciaEntreMediumYEspiritu(mediumId, espirituId);

        if (distancia > 50.0) {
            throw new EspirituMuyLejanoException(espiritu.getNombre(), medium.getNombre());
        }

        medium.invocar(espiritu);

        mediumRepository.actualizarPosicion(medium);
        espirituRepository.actualizarPosicion(espiritu);

        return espiritu;
    }

    @Override
    public List<Espiritu> espiritus(Long mediumId) {
        mediumRepository.verificarSiExisteMedium(mediumId);
        return espirituRepository.espiritusConectadosA(mediumId);
    }

    @Override
    public void exorcizar(Long idMediumExorcista, Long idMediumAExorcizar) {
        if (idMediumExorcista.equals(idMediumAExorcizar)) {
            throw new MismoIdException();
        }

        Medium mediumExorcista = mediumRepository.recuperar(idMediumExorcista)
                .orElseThrow(MediumNoEncontradoException::new);

        Medium mediumAExorcizar = mediumRepository.recuperar(idMediumAExorcizar)
                .orElseThrow(MediumNoEncontradoException::new);

        List<Angelical> angeles = espirituRepository.angelesConectadosA(idMediumExorcista);
        List<Demoniaco> demonios = espirituRepository.demoniosConectadosA(idMediumAExorcizar);

        mediumExorcista.exorcizar(mediumAExorcizar, angeles, demonios);

        mediumRepository.actualizar(mediumExorcista);
        mediumRepository.actualizar(mediumAExorcizar);
    }

    @Override
    public void mover(Long mediumId, Double latitud, Double longitud) {
        Medium medium = mediumRepository.recuperar(mediumId)
                .orElseThrow(MediumNoEncontradoException::new);

        Coordenada coordDestino = new Coordenada(latitud, longitud);
        Ubicacion ubicacionDestino = ubicacionRepository.recuperarPorCoordenada(coordDestino)
                .orElseThrow(UbicacionNoEncontradaException::new);

        mediumRepository.verificarQuePuedeMoverA(medium, coordDestino);

        Ubicacion ubicacionMedium = medium.getUbicacion();

        if (!ubicacionRepository.estanConectadas(ubicacionMedium.getId(), ubicacionDestino.getId())){
            throw new UbicacionLejanaException(ubicacionMedium.getNombre(), ubicacionDestino.getNombre());
        }

        medium.mover(ubicacionDestino, coordDestino);

        mediumRepository.actualizarPosicion(medium);
        espirituRepository.actualizarPosicionDeTodos(medium.getEspiritus(), coordDestino);
    }
}