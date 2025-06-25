package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Santuario;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Sort;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(TestServiceConfig.class)
public class AuditoriaTest {

    @Autowired
    private UbicacionService ubicacionService;

    @Autowired
    private MediumService mediumService;

    @Autowired
    private EspirituService espirituService;

    @Autowired
    private TestServiceImpl testService;

    private Ubicacion sesenta;
    private List<Coordenada> coordenadasSesenta;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;

    private Medium lolo;
    private Demoniaco crowley;

    @BeforeEach
    public void prepare() {
        coordenada1 = new Coordenada(50.0, 60.0);
        coordenada2 = new Coordenada(70.0, 80.0);
        coordenada3 = new Coordenada(70.0, 50.0);
        coordenadasSesenta = List.of(
                coordenada1, coordenada2, coordenada3
        );
        sesenta = new Cementerio("sesenta", 50, coordenadasSesenta);
        ubicacionService.crear(sesenta);

        lolo = new Medium("Lolo", 100, 10, sesenta, coordenada1);
        mediumService.crear(lolo);

        crowley = new Demoniaco("Crowley", sesenta, coordenada2);
        espirituService.crear(crowley);
    }

    @Test
    void testSeRegistraLaFechaAlCrearEspiritu() throws InterruptedException {
        var azira = new Angelical("Aziraphale", sesenta, coordenada3);
        espirituService.crear(azira);

        var aziraPersistido = espirituService.recuperar(azira.getId()).get();

        // espera 1000 milisegundos para que las Date sean diferentes
        Thread.sleep(1000);
        var datePosterior = new Date();

        assertNotNull(aziraPersistido.getCreatedAt());
        assertTrue(aziraPersistido.getCreatedAt().before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaAlCrearMedium() throws InterruptedException {
        var fabi = new Medium("Fabi", 100, 10, sesenta, coordenada2);
        mediumService.crear(fabi);

        var fabiPersistido = mediumService.recuperar(fabi.getId()).get();

        Thread.sleep(1000);
        var datePosterior = new Date();

        assertNotNull(fabiPersistido.getCreatedAt());
        assertTrue(fabiPersistido.getCreatedAt().before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaAlCrearUbicacion() throws InterruptedException {
        var coordenadasOf77 = List.of(new Coordenada(1.0, 2.0),
                new Coordenada(3.0, 4.0),
                new Coordenada(3.0, -4.0));
        var oficina77 = new Santuario("Oficina 77", 20, coordenadasOf77);
        ubicacionService.crear(oficina77);

        Thread.sleep(1000);
        var datePosterior = new Date();

        assertNotNull(oficina77.getCreatedAt());
        assertTrue(oficina77.getCreatedAt().before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaCuandoSeActualizaUnEspiritu() throws InterruptedException {
        var updatedAtAnterior = crowley.getUpdatedAt();
        Thread.sleep(1000);

        espirituService.conectar(crowley.getId(), lolo);
        var crowleyActualizado = espirituService.recuperar(crowley.getId()).get();

        var updatedAtActual = crowleyActualizado.getUpdatedAt();
        var createdAt = crowleyActualizado.getCreatedAt();

        Thread.sleep(1000);
        var datePosterior = new Date();

        assertTrue(updatedAtActual.after(updatedAtAnterior));
        assertTrue(updatedAtActual.after(createdAt));
        assertTrue(updatedAtActual.before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaCuandoSeActualizaUnMedium() throws InterruptedException {
        var updatedAtAnterior = lolo.getUpdatedAt();
        Thread.sleep(1000);

        mediumService.descansar(lolo.getId());
        var loloActualizado = mediumService.recuperar(lolo.getId()).get();

        var updatedAtActual = loloActualizado.getUpdatedAt();
        var createdAt = loloActualizado.getCreatedAt();

        Thread.sleep(1000);
        var datePosterior = new Date();

        assertTrue(updatedAtActual.after(updatedAtAnterior));
        assertTrue(updatedAtActual.after(createdAt));
        assertTrue(updatedAtActual.before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaCuandoSeActualizaUnaUbicacion() throws InterruptedException {
        var updatedAtAnterior = sesenta.getUpdatedAt();
        Thread.sleep(1000);

        sesenta.setFlujoDeEnergia(80);
        ubicacionService.actualizar(sesenta);
        var sesentaActualizado = ubicacionService.recuperar(sesenta.getId()).get();

        var updatedAtActual = sesentaActualizado.getUpdatedAt();
        var createdAt = sesentaActualizado.getCreatedAt();

        Thread.sleep(1000);
        var datePosterior = new Date();

        assertTrue(updatedAtActual.after(updatedAtAnterior));
        assertTrue(updatedAtActual.after(createdAt));
        assertTrue(updatedAtActual.before(datePosterior));
    }

    @Test
    void testUnaEntidadNoBorradaTieneElDeletedEnFalse() {
        var crowleyPersistido = espirituService.recuperar(crowley.getId()).get();

        assertFalse(crowleyPersistido.getDeleted());
    }

    @Test
    void testCuandoSeBorraUnaEntidadNoSePuedeRecuperar() {
        espirituService.eliminar(crowley);

        var crowleyBorrado = espirituService.recuperar(crowley.getId());

        assertTrue(crowleyBorrado.isEmpty());
    }

    @Test
    void testCuandoSeBorraUnaEntidadNoApareceEnLasQueries() {
        var demoniosPrevio = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1, 10);
        var primerDemonio = demoniosPrevio.stream().findFirst().get();

        espirituService.eliminar(crowley);

        var demonios = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1, 10);

        assertEquals(crowley.getId(), primerDemonio.getId());
        assertTrue(demonios.isEmpty());
    }

    @AfterEach
    public void cleanUp() {
        testService.cleanUp();
    }
}