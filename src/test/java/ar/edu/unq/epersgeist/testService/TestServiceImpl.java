package ar.edu.unq.epersgeist.testService;

import ar.edu.unq.epersgeist.persistencia.dao.*;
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

    public TestServiceImpl(EspirituDAO espirituDAO, MediumDAO mediumDAO, UbicacionDAO ubicacionDAO, UbicacionNeoDAO ubicacionNeoDAO,
                           PosicionDAO posicionDAO, UbicacionMongoDAO ubicacionMongoDAO, SnapshotDAO snapshotDAO) {
        this.mediumDAO = mediumDAO;
        this.espirituDAO = espirituDAO;
        this.ubicacionDAO = ubicacionDAO;
        this.ubicacionNeoDAO = ubicacionNeoDAO;
        this.posicionDAO = posicionDAO;
        this.ubicacionMongoDAO = ubicacionMongoDAO;
        this.snapshotDAO = snapshotDAO;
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
    }

}