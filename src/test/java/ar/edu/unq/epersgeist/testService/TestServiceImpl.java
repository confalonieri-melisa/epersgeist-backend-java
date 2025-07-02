package ar.edu.unq.epersgeist.testService;

import ar.edu.unq.epersgeist.persistencia.dao.*;
import ar.edu.unq.epersgeist.persistencia.repository.EventoRepository;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class TestServiceImpl implements TestService {
    private final MediumDAO mediumDAO;
    private final EspirituDAO espirituDAO;
    private final UbicacionDAO ubicacionDAO;
    private final UbicacionNeoDAO ubicacionNeoDAO;
    private final PosicionDAO posicionDAO;
    private final UbicacionMongoDAO ubicacionMongoDAO;
    private final SnapshotDAO snapshotDAO;
    private final EventoRepository eventoRepository;
    private final RealidadRepository realidadRepository;

    public TestServiceImpl(EspirituDAO espirituDAO, MediumDAO mediumDAO, UbicacionDAO ubicacionDAO, UbicacionNeoDAO ubicacionNeoDAO,
                           PosicionDAO posicionDAO, UbicacionMongoDAO ubicacionMongoDAO, SnapshotDAO snapshotDAO,
                           EventoRepository eventoRepository, RealidadRepository realidadRepository) {
        this.mediumDAO = mediumDAO;
        this.espirituDAO = espirituDAO;
        this.ubicacionDAO = ubicacionDAO;
        this.ubicacionNeoDAO = ubicacionNeoDAO;
        this.posicionDAO = posicionDAO;
        this.ubicacionMongoDAO = ubicacionMongoDAO;
        this.snapshotDAO = snapshotDAO;
        this.eventoRepository = eventoRepository;
        this.realidadRepository = realidadRepository;
    }

    @Override
    public void cleanUp() {
        espirituDAO.deleteAllHard();
        mediumDAO.deleteAllHard();
        ubicacionDAO.deleteAllHard();
        ubicacionNeoDAO.deleteAllHard();
        posicionDAO.deleteAll();
        ubicacionMongoDAO.deleteAll();
        snapshotDAO.deleteAll();
        eventoRepository.deleteAll();
        realidadRepository.deleteAll();
    }
}