package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.RealidadNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.modelo.EventoConectar;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.TipoEvento;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.mapper.EspirituMapper;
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
public class RealidadServiceTest {
    @Autowired
    private RealidadService realidadService;
    @Autowired
    private MediumService mediumService;
    @Autowired
    private EspirituService espirituService;
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private EventoService eventoService;
    @Autowired
    private TestServiceImpl testService;
    @Autowired
    private EspirituMapper mapper;

    private Ubicacion dostrece;
    private List<Coordenada> coordenadasDostrece;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;
    private Medium lolo;
    private Demoniaco git;
    private Angelical boo;

    private Evento trigger;

    @BeforeEach
    void prepare() {
        coordenada1 = new Coordenada(0.0, 0.0);
        coordenada2 = new Coordenada(0.0, 0.0494);
        coordenada3 = new Coordenada(0.0261, 0.0247);
        coordenadasDostrece = List.of(
                coordenada1, coordenada2, coordenada3
        );
        dostrece = new Cementerio("213", 70, coordenadasDostrece);
        ubicacionService.crear(dostrece);

        lolo = new Medium("Lolo", 100, 10, dostrece, coordenada3);
        mediumService.crear(lolo);

        git = new Demoniaco("Octocat", dostrece, coordenada1);
        espirituService.crear(git);
        boo = new Angelical("Boo", dostrece, coordenada2);
        espirituService.crear(boo);

        trigger = new EventoConectar(TipoEvento.TRIGGER, lolo.getId(), git.getId());
        eventoService.crear(trigger);
    }

    @Test
    void testCrearRealidadParalela() {
        var espiritus = mapper.toRavenList(List.of(git, boo));

        RealidadParalela realidadA = new RealidadParalela("realidadA", trigger, espiritus);
        var realidadPersistida = realidadService.crear(realidadA);

        assertEquals(realidadA.getNombre(), realidadPersistida.getNombre());
    }

    @Test
    void testRecuperarRealidadParalela() {
        var espiritus = mapper.toRavenList(List.of(git, boo));

        RealidadParalela realidadC = new RealidadParalela("realidadC", trigger, espiritus);
        var realidadPersistida = realidadService.crear(realidadC);

        var realidadRecuperada = realidadService.recuperar(realidadPersistida.getId());

        assertEquals(realidadC.getNombre(), realidadRecuperada.getNombre());
    }

    @Test
    void testRecuperarRealidadParalelaInexistente() {
        String id = "IdInexistente";

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.recuperar(id);
        });
    }

    @Test
    void testRecuperarTodasLasRealidadesParalelas() {
        var espiritus = mapper.toRavenList(List.of(git, boo));

        RealidadParalela realidadB = new RealidadParalela("realidadB", trigger, espiritus);
        realidadService.crear(realidadB);

        var todasLasRealidades = realidadService.recuperarTodos();

        assertEquals(1, todasLasRealidades.size());
    }

    @Test
    void testActualizarRealidadParalela() {
        var espiritus = mapper.toRavenList(List.of(git, boo));

        RealidadParalela realidadD = new RealidadParalela("realidadD", trigger, espiritus);
        var realidadPersistida = realidadService.crear(realidadD);

        realidadPersistida.setNombre("realidadDActualizada");
        realidadService.actualizar(realidadPersistida);

        assertEquals("realidadDActualizada", realidadD.getNombre());
    }

    @Test
    void testActualizarRealidadParalelaInexistente() {
        RealidadParalela realidad = new RealidadParalela("realidadInexistente", trigger, List.of());

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.actualizar(realidad);
        });
    }

    @Test
    void testEliminarRealidadParalela() {
        var espiritus = mapper.toRavenList(List.of(git, boo));

        RealidadParalela realidadE = new RealidadParalela("realidadE", trigger, espiritus);
        var realidadPersistida = realidadService.crear(realidadE);

        realidadService.eliminar(realidadPersistida.getId());

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.recuperar(realidadPersistida.getId());
        });
    }

    @Test
    void testEliminarRealidadParalelaInexistente() {
        String id = "IdInexistente";

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.eliminar(id);
        });
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}