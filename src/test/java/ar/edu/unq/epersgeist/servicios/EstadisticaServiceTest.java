package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.exception.SantuarioCorruptoNoEncontradoException;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.List;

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

    private List<Coordenada> coordenadasOficina77;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;

    private List<Coordenada> coordenadasSesenta;
    private Coordenada coordenada4;
    private Coordenada coordenada5;
    private Coordenada coordenada6;

    @BeforeEach
    void prepare() {
        coordenada1 = new Coordenada(10.0, 20.0);
        coordenada2 = new Coordenada(30.0, 40.0);
        coordenada3 = new Coordenada(30.0, -40.0);
        coordenadasOficina77 = List.of(
                coordenada1, coordenada2, coordenada3
        );
        oficina77 = new Santuario("oficina77", 70, coordenadasOficina77);
        ubicacionService.crear(oficina77);

        coordenada4 = new Coordenada(1.0, 2.0);
        coordenada5 = new Coordenada(3.0, 4.0);
        coordenada6 = new Coordenada(3.0, -4.0);
        coordenadasSesenta = List.of(
                coordenada4, coordenada5, coordenada6
        );
        sesenta = new Santuario("sesenta", 50, coordenadasSesenta);
        ubicacionService.crear(sesenta);

        crowley = new Demoniaco("Crowley", oficina77, coordenada1);
        espirituService.crear(crowley);

        duskull = new Demoniaco("Duskull", oficina77, coordenada2);
        espirituService.crear(duskull);

        git = new Demoniaco("Git", sesenta, coordenada4);
        espirituService.crear(git);

        olol = new Medium("Evil Lolo", 100, 2, oficina77, coordenada1);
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
        var coordenada7 = new Coordenada(50.0, 60.0);
        var coordenada8 = new Coordenada(70.0, 80.0);
        var coordenada9 = new Coordenada(90.0, -80.0);
        var coordenadasTreintaysieteb = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion treintaysieteb = new Cementerio("37b", 30, coordenadasTreintaysieteb);
        ubicacionService.crear(treintaysieteb);

        var fabi = new Medium("Fabi", 100, 50, treintaysieteb, coordenada7);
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
        var boo = new Angelical("Boo", oficina77, coordenada1);
        var aziraphale = new Angelical("Aziraphale", oficina77, coordenada1);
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

        oficina77 = new Santuario("Oficina 77", 50, coordenadasOficina77);
        sesenta = new Santuario("Sesenta", 50, coordenadasSesenta);
        ubicacionService.crear(oficina77);
        ubicacionService.crear(sesenta);

        var boo = new Angelical("Boo", oficina77, coordenada1);
        var aziraphale = new Angelical("Aziraphale", oficina77, coordenada1);
        espirituService.crear(boo);
        espirituService.crear(aziraphale);

        var casper = new Angelical("casper", sesenta, coordenada4);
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
