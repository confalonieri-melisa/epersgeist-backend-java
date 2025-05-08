package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.exception.MediumNoEncontradoException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionDAO;
import ar.edu.unq.epersgeist.servicios.MediumService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MediumServiceImpl implements MediumService {
    private final MediumDAO mediumDAO;
    private final EspirituDAO espirituDAO;
    private final UbicacionDAO ubicacionDAO;

    public MediumServiceImpl(MediumDAO mediumDAO, EspirituDAO espirituDAO, UbicacionDAO ubicacionDAO) {
        this.mediumDAO = mediumDAO;
        this.espirituDAO = espirituDAO;
        this.ubicacionDAO = ubicacionDAO;
    }

    @Override
    public Medium crear(Medium medium) {
        return this.mediumDAO.save(medium);
    }

    @Override
    public Optional<Medium> recuperar(Long mediumId) {
        return this.mediumDAO.findById(mediumId);
    }

    @Override
    public List<Medium> recuperarTodos() {
        return this.mediumDAO.mediumsOrdenados();
    }

    @Override
    public void actualizar(Medium medium) {
        if (medium.getId() == null) {
            throw new MediumNoEncontradoException();
        }
        this.mediumDAO.save(medium);
    }

    @Override
    public void eliminar(Medium medium) {
        if (medium.getId() == null) {
            throw new MediumNoEncontradoException();
        }
        this.espirituDAO.desvincularEspiritus(medium.getId());
        mediumDAO.softDelete(medium.getId());
    }

    @Override
    public void descansar(Long mediumId) {
        Medium medium = this.mediumDAO.findById(mediumId)
                        .orElseThrow(MediumNoEncontradoException::new);
        medium.descansar();
        this.mediumDAO.save(medium);
    }

    @Override
    public Espiritu invocar(Long mediumId, Long espirituId) {
        Medium medium = this.mediumDAO.findById(mediumId)
                .orElseThrow(MediumNoEncontradoException::new);

        Espiritu espiritu = this.espirituDAO.findById(espirituId)
                .orElseThrow(EspirituNoEncontradoException::new);

        medium.invocar(espiritu);
        this.mediumDAO.save(medium);

        return espiritu;
    }

    @Override
    public List<Espiritu> espiritus(Long mediumId) {
        if(!mediumDAO.existsById(mediumId)) {
            throw new MediumNoEncontradoException();
        }
        return this.espirituDAO.espiritusConectadosA(mediumId);
    }

    @Override
    public void exorcizar(Long idMediumExorcista, Long idMediumAExorcizar) {
        Medium mediumExorcista = this.mediumDAO.findById(idMediumExorcista)
                .orElseThrow(MediumNoEncontradoException::new);

        Medium mediumAExorcizar = this.mediumDAO.findById(idMediumAExorcizar)
                .orElseThrow(MediumNoEncontradoException::new);

        List<Angelical> angeles = espirituDAO.angelesConectadosA(idMediumExorcista);
        List<Demoniaco> demonios = espirituDAO.demoniosConectadosA(idMediumAExorcizar);

        mediumExorcista.exorcizar(mediumAExorcizar, angeles, demonios);

        mediumDAO.save(mediumExorcista);
        mediumDAO.save(mediumAExorcizar);
    }

    @Override
    public void mover(Long mediumId, Long ubicacionId) {
        Medium medium = this.mediumDAO.findById(mediumId)
                .orElseThrow(MediumNoEncontradoException::new);
        Ubicacion ubicacion = this.ubicacionDAO.findById(ubicacionId)
                .orElseThrow(UbicacionNoEncontradaException::new);

        medium.mover(ubicacion);

        mediumDAO.save(medium);
    }
}
