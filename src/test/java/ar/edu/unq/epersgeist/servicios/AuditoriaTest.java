package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;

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
    private Medium lolo;
    private Demoniaco crowley;
    private Date dateInicial;

    @BeforeEach
    public void prepare() {
        dateInicial = new Date();

        sesenta = new Cementerio("sesenta", 50);
        ubicacionService.crear(sesenta);

        lolo = new Medium("Lolo", 100, 10, sesenta);
        mediumService.crear(lolo);

        crowley = new Demoniaco("Crowley", sesenta);
        espirituService.crear(crowley);
    }

    @Test
    void testSeRegistraLaFechaAlCrearEspiritu() throws InterruptedException {
        var azira = new Angelical("Aziraphale", sesenta);
        espirituService.crear(azira);

        // espera 100 milisegundos para que las Date sean diferentes
        Thread.sleep(100);
        var datePosterior = new Date();

        assertNotNull(azira.getCreatedAt());
        assertTrue(azira.getCreatedAt().after(dateInicial));
        assertTrue(azira.getCreatedAt().before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaAlCrearMedium() throws InterruptedException {
        var fabi = new Medium("Fabi", 100, 10, sesenta);

        mediumService.crear(fabi);

        var fabiPersistido = mediumService.recuperar(fabi.getId()).get();

        Thread.sleep(100);
        var datePosterior = new Date();

        assertNotNull(fabiPersistido.getCreatedAt());
        assertTrue(fabiPersistido.getCreatedAt().after(dateInicial));
        assertTrue(fabiPersistido.getCreatedAt().before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaAlCrearUbicacion() throws InterruptedException {
        var oficina77 = new Santuario("Oficina 77", 20);

        ubicacionService.crear(oficina77);

        Thread.sleep(100);
        var datePosterior = new Date();

        assertNotNull(oficina77.getCreatedAt());
        assertTrue(oficina77.getCreatedAt().after(dateInicial));
        assertTrue(oficina77.getCreatedAt().before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaCuandoSeActualizaUnEspiritu() throws InterruptedException {
        var updatedAtAnterior = crowley.getUpdatedAt();

        espirituService.conectar(crowley.getId(), lolo);

        var crowleyActualizado = espirituService.recuperar(crowley.getId()).get();

        var updatedAtActual = crowleyActualizado.getUpdatedAt();
        var createdAt = crowleyActualizado.getCreatedAt();

        Thread.sleep(100);
        var datePosterior = new Date();

        assertTrue(updatedAtActual.after(updatedAtAnterior));
        assertTrue(updatedAtActual.after(createdAt));
        assertTrue(updatedAtActual.after(dateInicial));
        assertTrue(updatedAtActual.before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaCuandoSeActualizaUnMedium() throws InterruptedException {
        var updatedAtAnterior = lolo.getUpdatedAt();

        mediumService.descansar(lolo.getId());

        var loloActualizado = mediumService.recuperar(lolo.getId()).get();

        var updatedAtActual = loloActualizado.getUpdatedAt();
        var createdAt = loloActualizado.getCreatedAt();

        Thread.sleep(100);
        var datePosterior = new Date();

        assertTrue(updatedAtActual.after(updatedAtAnterior));
        assertTrue(updatedAtActual.after(createdAt));
        assertTrue(updatedAtActual.after(dateInicial));
        assertTrue(updatedAtActual.before(datePosterior));
    }

    @Test
    void testSeRegistraLaFechaCuandoSeActualizaUnaUbicacion() throws InterruptedException {
        var updatedAtAnterior = sesenta.getUpdatedAt();

        sesenta.setFlujoDeEnergia(80);
        ubicacionService.actualizar(sesenta);

        var sesentaActualizado = ubicacionService.recuperar(sesenta.getId()).get();

        var updatedAtActual = sesentaActualizado.getUpdatedAt();
        var createdAt = sesentaActualizado.getCreatedAt();

        Thread.sleep(100);
        var datePosterior = new Date();

        assertTrue(updatedAtActual.after(updatedAtAnterior));
        assertTrue(updatedAtActual.after(createdAt));
        assertTrue(updatedAtActual.after(dateInicial));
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
