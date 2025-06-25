package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Santuario;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import java.util.List;

@SpringBootTest
@Import(TestServiceConfig.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CentralityTest {
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private TestServiceImpl testService;
    @Autowired
    private DataService dataService;

    private Ubicacion a;
    private Ubicacion b;
    private Ubicacion c;
    private Ubicacion d;
    private Ubicacion e;

    @BeforeEach
    void prepare() {
        var coordenada = new Coordenada(0.0,0.0);
        var coordenada2 = new Coordenada(0.0, 1.0);
        var coordenada3 = new Coordenada(1.0, 2.0);

        a = new Santuario("a", 10, List.of(coordenada, coordenada2, coordenada3));
        b = new Santuario("b", 20, List.of(coordenada, coordenada2, coordenada3));
        c = new Santuario("c", 30, List.of(coordenada, coordenada2, coordenada3));
        d = new Santuario("d", 40, List.of(coordenada, coordenada2, coordenada3));
        e = new Santuario("e", 50, List.of(coordenada, coordenada2, coordenada3));

        ubicacionService.crear(a);
        ubicacionService.crear(b);
        ubicacionService.crear(c);
        ubicacionService.crear(d);
        ubicacionService.crear(e);
    }

    @Test
    void testAlgoritmoClosenessCentralityUbicacionesConectadas() {
        ubicacionService.conectar(a.getId(), b.getId());
        ubicacionService.conectar(b.getId(), a.getId());
        ubicacionService.conectar(a.getId(), c.getId());
        ubicacionService.conectar(c.getId(), a.getId());
        ubicacionService.conectar(b.getId(), c.getId());
        ubicacionService.conectar(c.getId(), b.getId());
        ubicacionService.conectar(c.getId(), d.getId());
        ubicacionService.conectar(d.getId(), c.getId());
        ubicacionService.conectar(b.getId(), d.getId());
        ubicacionService.conectar(d.getId(), b.getId());
        ubicacionService.conectar(d.getId(), e.getId());
        ubicacionService.conectar(e.getId(), d.getId());
        ubicacionService.conectar(b.getId(), e.getId());
        ubicacionService.conectar(e.getId(), b.getId());

        var ids = List.of(a.getId(), b.getId(), c.getId(), d.getId(), e.getId());
        var ubicacionCentrality = ubicacionService.closenessOf(ids);

        assertEquals(b.getId(), ubicacionCentrality.get(1).ubicacion().getId());
        assertEquals(0.25, ubicacionCentrality.get(1).closeness());

        assertEquals(e.getId(), ubicacionCentrality.get(4).ubicacion().getId());
        assertEquals(0.16666666666666666, ubicacionCentrality.get(4).closeness());
    }

    @Test
    void testAlgoritmoClosenessCentralityUbicacionesNOConectadas() {
        var ids = List.of(a.getId(), b.getId(), c.getId(), d.getId(), e.getId());
        var ubicacionCentrality = ubicacionService.closenessOf(ids);

        assertEquals(b.getId(), ubicacionCentrality.get(1).ubicacion().getId());
        assertEquals(0, ubicacionCentrality.get(1).closeness());

        assertEquals(e.getId(), ubicacionCentrality.get(4).ubicacion().getId());
        assertEquals(0, ubicacionCentrality.get(4).closeness());
    }

    @Test
    void testAlgoritmoClosenessCentralityUbicacionesInexistentesFalla() {
        var ids = List.of((long) -1);

        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.closenessOf(ids));
    }

    @Test
    void testAlgoritmoDegreeCentralityUbicacionesConectadas() {
        ubicacionService.conectar(a.getId(), b.getId());
        ubicacionService.conectar(b.getId(), a.getId());
        ubicacionService.conectar(a.getId(), c.getId());
        ubicacionService.conectar(c.getId(), a.getId());
        ubicacionService.conectar(b.getId(), c.getId());
        ubicacionService.conectar(c.getId(), b.getId());
        ubicacionService.conectar(c.getId(), d.getId());
        ubicacionService.conectar(d.getId(), c.getId());
        ubicacionService.conectar(b.getId(), d.getId());
        ubicacionService.conectar(d.getId(), b.getId());
        ubicacionService.conectar(d.getId(), e.getId());
        ubicacionService.conectar(e.getId(), d.getId());
        ubicacionService.conectar(b.getId(), e.getId());
        ubicacionService.conectar(e.getId(), b.getId());

        var ids = List.of(a.getId(), b.getId(), c.getId(), d.getId(), e.getId());
        var ubicacionDegree = ubicacionService.degreeOf(ids);

        assertEquals(b.getId(), ubicacionDegree.get(1).ubicacion().getId());
        assertEquals(1, ubicacionDegree.get(1).degree());

        assertEquals(e.getId(), ubicacionDegree.get(4).ubicacion().getId());
        assertEquals(0.50, ubicacionDegree.get(4).degree());
    }

    @Test
    void testAlgoritmoDegreeCentralityUbicacionesNOConectadas() {
        var ids = List.of(a.getId(), b.getId(), c.getId(), d.getId(), e.getId());
        var ubicacionDegree = ubicacionService.degreeOf(ids);

        assertEquals(b.getId(), ubicacionDegree.get(1).ubicacion().getId());
        assertEquals(0, ubicacionDegree.get(1).degree());

        assertEquals(e.getId(), ubicacionDegree.get(4).ubicacion().getId());
        assertEquals(0, ubicacionDegree.get(4).degree());
    }

    @Test
    void testAlgoritmoDegreeCentralityUbicacionesInexistentesFalla() {
        var ids = List.of((long) -1);

        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.degreeOf(ids));
    }

    //@Test
    //Descomentar bajo su propio riesgo
    void crear100UbicacionesYConectarlas() {
        Long primerId = dataService.crear100UbicacionesSQL();
        dataService.crear100UbicacionesYConectarlasNEO(primerId);
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}