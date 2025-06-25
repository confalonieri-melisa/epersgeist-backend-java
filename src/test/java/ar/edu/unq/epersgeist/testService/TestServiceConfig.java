package ar.edu.unq.epersgeist.testService;

import ar.edu.unq.epersgeist.persistencia.dao.*;
import ar.edu.unq.epersgeist.persistencia.repository.EventoRepository;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class TestServiceConfig {
    @Bean
    public TestService testService(EspirituDAO espirituDAO, MediumDAO mediumDAO, UbicacionDAO ubicacionDAO, UbicacionNeoDAO ubicacionNeoDAO,
                                   PosicionDAO posicionDAO, UbicacionMongoDAO ubicacionMongoDAO, SnapshotDAO snapshotDAO,
                                   EventoRepository eventoRepository, RealidadRepository realidadRepository) {
        return new TestServiceImpl(espirituDAO, mediumDAO, ubicacionDAO, ubicacionNeoDAO, posicionDAO, ubicacionMongoDAO, snapshotDAO,
                eventoRepository, realidadRepository);
    }
}