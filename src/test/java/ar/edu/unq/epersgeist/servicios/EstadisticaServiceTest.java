package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.modelo.exception.SantuarioCorruptoNoEncontradoException;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(TestServiceConfig.class)
public class EstadisticaServiceTest {

    @Autowired
    private UbicacionService ubicacionService;

    @Autowired
    private MediumService mediumService;

    @Autowired
    private EspirituService espirituService;

    @Autowired
    private EstadisticaService estadisticaService;

    @Autowired
    private TestServiceImpl testService;

    private Santuario oficina77;
    private Santuario sesenta;
    private Demoniaco crowley;
    private Demoniaco duskull;
    private Demoniaco git;
    private Medium olol;

    @BeforeEach
    void prepare() {
        oficina77 = new Santuario("Oficina 77", 50);
        ubicacionService.crear(oficina77);

        sesenta = new Santuario("Sesenta", 50);
        ubicacionService.crear(sesenta);

        crowley = new Demoniaco("Crowley", oficina77);
        espirituService.crear(crowley);

        duskull = new Demoniaco("Duskull", oficina77);
        espirituService.crear(duskull);

        git = new Demoniaco("Git", sesenta);
        espirituService.crear(git);

        olol = new Medium("Evil Lolo", 100, 2, oficina77);
        mediumService.crear(olol);
    }

    @Test
    void testNoSeEncuentraSantuarioCorruptoPorqueNoHayUbicaciones() {
        testService.cleanUp();

        assertThrows(SantuarioCorruptoNoEncontradoException.class, () ->
                estadisticaService.santuarioCorrupto());
    }

    @Test
    void testNoSeEncuentraSantuarioCorruptoPorqueNoHayEspiritus() {
        testService.cleanUp();
        var treintaysieteb = new Santuario("37b", 30);
        ubicacionService.crear(treintaysieteb);
        var fabi = new Medium("Fabi", 100, 50, treintaysieteb);
        mediumService.crear(fabi);

        assertThrows(SantuarioCorruptoNoEncontradoException.class, () ->
                estadisticaService.santuarioCorrupto());
    }

    @Test
    void testSeEncuentraSantuarioCorrupto() {
        espirituService.conectar(duskull.getId(), olol);

        var reporte = estadisticaService.santuarioCorrupto();

        assertEquals(reporte.getNombre(), oficina77.getNombre());
        assertEquals(reporte.getMedium().getId(), olol.getId());
        assertEquals(1, reporte.getCantidadDemoniosLibres());
        assertEquals(2, reporte.getCantidadDemoniosTotal());
    }

    @Test
    void testNoHayMediumConDemoniosEnElSantuarioCorrupto() {
        var reporte = estadisticaService.santuarioCorrupto();

        assertEquals(reporte.getNombre(), oficina77.getNombre());
        assertNull(reporte.getMedium());
        assertEquals(2, reporte.getCantidadDemoniosLibres());
        assertEquals(2, reporte.getCantidadDemoniosTotal());
    }

    @Test
    void testElSantuarioCorruptoEsElQueTieneMayorDiferenciaDeDemoniosSobreAngeles() {
        var boo = new Angelical("Boo", oficina77);
        var aziraphale = new Angelical("Aziraphale", oficina77);
        espirituService.crear(boo);
        espirituService.crear(aziraphale);

        var reporte = estadisticaService.santuarioCorrupto();

        assertEquals(reporte.getNombre(), sesenta.getNombre());
        assertNull(reporte.getMedium());
        assertEquals(1, reporte.getCantidadDemoniosLibres());
        assertEquals(1, reporte.getCantidadDemoniosTotal());
    }

    @Test
    void testSiNoHayDemoniosElSantuarioMasCercanoASerCorruptoEsElQueMenosAngelesTenga() {
        testService.cleanUp();

        oficina77 = new Santuario("Oficina 77", 50);
        sesenta = new Santuario("Sesenta", 50);
        ubicacionService.crear(oficina77);
        ubicacionService.crear(sesenta);

        var boo = new Angelical("Boo", oficina77);
        var aziraphale = new Angelical("Aziraphale", oficina77);
        espirituService.crear(boo);
        espirituService.crear(aziraphale);

        var casper = new Angelical("casper", sesenta);
        espirituService.crear(casper);

        var reporte = estadisticaService.santuarioCorrupto();

        assertEquals(reporte.getNombre(), sesenta.getNombre());
        assertNull(reporte.getMedium());
        assertEquals(0, reporte.getCantidadDemoniosLibres());
        assertEquals(0, reporte.getCantidadDemoniosTotal());
    }
    
    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}
