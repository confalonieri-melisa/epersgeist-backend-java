package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.controller.dto.CoordenadaDTO;
import ar.edu.unq.epersgeist.exception.*;
import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.persistencia.mapper.GeoMapper;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.MediumRepository;
import ar.edu.unq.epersgeist.persistencia.repository.PosicionRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.servicios.MediumService;
import jakarta.transaction.Transactional;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MediumServiceImpl implements MediumService {
    private final MediumRepository mediumRepository;
    private final EspirituRepository espirituRepository;
    private final UbicacionRepository ubicacionRepository;
    private final PosicionRepository posicionRepository;
    private final GeoMapper geoMapper;

    public MediumServiceImpl(MediumRepository mediumRepository, EspirituRepository espirituRepository,
                             UbicacionRepository ubicacionRepository, PosicionRepository posicionRepository, GeoMapper geoMapper) {
        this.mediumRepository = mediumRepository;
        this.espirituRepository = espirituRepository;
        this.ubicacionRepository = ubicacionRepository;
        this.posicionRepository = posicionRepository;
        this.geoMapper = geoMapper;
    }

    @Override
    public Medium crear(Medium medium, CoordenadaDTO coordenadaDTO) {
        GeoJsonPoint coordenada = geoMapper.toPoint(coordenadaDTO);
        ubicacionRepository.verificarCoordenadaEnUbicacion(coordenada, medium.getUbicacion());

        var persistida = mediumRepository.crear(medium);
        posicionRepository.guardar(persistida.getId(), "Medium", coordenada);

        return persistida;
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
        posicionRepository.eliminar(medium.getId(), "Medium");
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

        medium.invocar(espiritu);
        mediumRepository.actualizar(medium);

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
    public void mover(Long mediumId, Long ubicacionId) {
        Medium medium = mediumRepository.recuperar(mediumId)
                .orElseThrow(MediumNoEncontradoException::new);
        Ubicacion ubicacion = ubicacionRepository.recuperar(ubicacionId)
                .orElseThrow(UbicacionNoEncontradaException::new);
        Ubicacion ubicacionMedium = medium.getUbicacion();

        if (!ubicacionRepository.estanConectadas(ubicacionMedium.getId(), ubicacionId)){
            throw new UbicacionLejanaException(ubicacionMedium.getNombre(), ubicacion.getNombre());
        }

        medium.mover(ubicacion);

        mediumRepository.actualizar(medium);
    }
}
