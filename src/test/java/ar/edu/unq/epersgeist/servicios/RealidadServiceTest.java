package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.DominarRecursivoException;
import ar.edu.unq.epersgeist.exception.MismoIdException;
import ar.edu.unq.epersgeist.exception.NoExisteEstadoPrevioException;
import ar.edu.unq.epersgeist.exception.RealidadNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(TestServiceConfig.class)
public class RealidadServiceTest {
    @Autowired
    private RealidadService realidadService;
    @Autowired
    private EspirituService espirituService;
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private TestServiceImpl testService;

    private Ubicacion dostrece;
    private List<Coordenada> coordenadasDostrece;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;
    private Demoniaco crowley;
    private Angelical castiel;
    private Demoniaco git;
    private Angelical boo;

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

        crowley = new Demoniaco("Crowley", dostrece, coordenada2);
        espirituService.crear(crowley);
        castiel = new Angelical("Castiel", dostrece, coordenada3);
        espirituService.crear(castiel);
        git = new Demoniaco("Git", dostrece, coordenada3);
        espirituService.crear(git);
        boo = new Angelical("Boo", dostrece, coordenada2);
        espirituService.crear(boo);
    }

    @Test
    void testSeCreaUnaRealidadParalelaAlDominar() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        var realidadRecuperada = realidadService.recuperar(realidadParalela.getId());

        assertEquals(realidadParalela.getNombre(), realidadRecuperada.getNombre());
    }

    @Test
    void testRecuperarRealidadParalela() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        var realidadRecuperada = realidadService.recuperar(realidadParalela.getId());

        assertEquals(realidadParalela.getNombre(), realidadRecuperada.getNombre());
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
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        var todasLasRealidades = realidadService.recuperarTodos();

        assertEquals(1, todasLasRealidades.size());
        assertEquals(todasLasRealidades.get(0).getNombre(), realidadParalela.getNombre());
    }

    @Test
    void testActualizarRealidadParalela() {
        var realidadPersistida = espirituService.dominar(castiel.getId(), crowley.getId());
        realidadPersistida.setNombre("realidadDActualizada");

        realidadService.actualizar(realidadPersistida);

        assertEquals("realidadDActualizada", realidadPersistida.getNombre());
    }

    @Test
    void testActualizarRealidadParalelaInexistente() {
        RealidadParalela realidad = new RealidadParalela(new Evento(), List.of());

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.actualizar(realidad);
        });
    }

    @Test
    void testEliminarRealidadParalela() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        realidadService.eliminar(realidadParalela.getId());

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.recuperar(realidadParalela.getId());
        });
    }

    @Test
    void testEliminarRealidadParalelaInexistente() {
        String id = "IdInexistente";

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.eliminar(id);
        });
    }

    @Test
    void laCorrupcionDeUnaRealidadParalelaDondeSoloDominaUnDemoniacoEsVeinte() {
        var realidadParalela = espirituService.dominar(crowley.getId(), castiel.getId());

        var corrupcion = realidadService.calcularCorrupcion(realidadParalela.getId());

        assertEquals(20, corrupcion.getCorrupcionFinal());
    }

    @Test
    void laCorrupcionDeUnaRealidadParalelaDondeSoloDominaUnAngelicalEsCero() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        var corrupcion = realidadService.calcularCorrupcion(realidadParalela.getId());

        assertEquals(0, corrupcion.getCorrupcionFinal());
    }

    @Test
    void laCorrupcionDeUnaRealidadParalelaEsLaDiferenciaEntreDominantes() {
        //no es bdsm
        espirituService.dominar(castiel.getId(), crowley.getId());
        var realidadParalela = espirituService.dominar(git.getId(), boo.getId());

        var corrupcion = realidadService.calcularCorrupcion(realidadParalela.getId());

        assertEquals(10, corrupcion.getCorrupcionFinal());
    }

    @Test
    void laCorrupcionDeLaRealidadPrincipalImpactaEnLaRealidadParalelaSiguiente() {
        var realidadParalela1 = espirituService.dominar(crowley.getId(), castiel.getId());
        var realidadParalela2 = espirituService.dominar(git.getId(), boo.getId());

        var corrupcion1 = realidadService.calcularCorrupcion(realidadParalela1.getId());
        var corrupcion2 = realidadService.calcularCorrupcion(realidadParalela2.getId());

        assertEquals(20, corrupcion1.getCorrupcionFinal());
        assertEquals(40, corrupcion2.getCorrupcionFinal());
    }

    //whatIf
    @Test
    void testSePuedeSimularUnEventoDeDominarEnUnaRealidadParalela() {
        // Castiel -> Crowley esta en SQL (realidad principal)
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        // Castiel -> Git no esta en SQL (es una simulacion)
        realidadService.simularDominar(realidadParalela, castiel, git);

        //Recuperados de la realidad principal
        Espiritu crowleyActualizado = espirituService.recuperar(crowley.getId()).get();
        Espiritu gitActualizado = espirituService.recuperar(git.getId()).get();

        assertEquals(crowleyActualizado.getDominante().getId(), castiel.getId());
        assertNull(gitActualizado.getDominante());

        var realidadRecuperada = realidadService.recuperar(realidadParalela.getId());

        assertEquals(2, realidadRecuperada.getEventos().size());
    }

    @Test
    void testSePuedeCalcularLaCorrupcionConEventosSimulados() {
        var realidadParalela = espirituService.dominar(crowley.getId(), castiel.getId());

        realidadService.simularDominar(realidadParalela, git, boo);

        var corrupcion = realidadService.calcularCorrupcion(realidadParalela.getId());

        assertEquals(40, corrupcion.getCorrupcionFinal());
    }

    @Test
    void testSePuedenSimularLaDominacionRecursiva() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        assertThrows(DominarRecursivoException.class, () ->
                espirituService.dominar(crowley.getId(), castiel.getId()));

        // no importan las reglas
        realidadService.simularDominar(realidadParalela, crowley, castiel);

        var realidadRecuperada = realidadService.recuperar(realidadParalela.getId());

        assertEquals(2, realidadRecuperada.getEventos().size());
    }

    @Test
    void testLineaTemporal() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());
        var realidadParalela2 = realidadService.simularDominar(realidadParalela, git, boo);
        realidadService.simularDominar(realidadParalela2, boo, castiel);

        var lineaTemporal = realidadService.lineaTemporal(realidadParalela.getId());

        assertEquals(3, lineaTemporal.size());
        assertEquals(realidadParalela.getId(), lineaTemporal.get(0).getId());
    }

    @Test
    void testRestaurarEstadoPrevio() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());
        var realidadParalela2 = realidadService.simularDominar(realidadParalela, git, boo);
        realidadService.simularDominar(realidadParalela2, boo, castiel);

        var estadoPrevio = realidadService.restaurarEstadoPrevio(realidadParalela.getId());

        assertEquals(realidadParalela.getId(), estadoPrevio.getId());
        // El estado previo tiene el evento trigger de esa realidad y la
        // dominación de git a boo
        assertEquals(2, estadoPrevio.getEventos().size());
    }

    @Test
    void testNoExisteEstadoPrevio() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());

        assertThrows(NoExisteEstadoPrevioException.class, () -> {
            realidadService.restaurarEstadoPrevio(realidadParalela.getId());
        });
    }

    @Test
    void testNoSePuedePedirElEstadoPrevioDeUnaRealidadInexistente() {
        String id = "IdInexistente";

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.restaurarEstadoPrevio(id);
            ;
        });

    }

    @Test
    void testUltimaModificacion() {
        var realidadParalela = espirituService.dominar(castiel.getId(), crowley.getId());
        var instantePrevio = LocalDateTime.now();

        realidadService.simularDominar(realidadParalela, git, boo);
        var ultimaModificacion = realidadService.ultimaModificacion(realidadParalela.getId());

        assertTrue(ultimaModificacion.isAfter(instantePrevio));
    }

    @Test
    void testNoSePuedePedirLaUltimaModificacionDeUnaRealidadInexistente() {
        String id = "IdInexistente";

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.ultimaModificacion(id);
        });
    }

    @Test
    void testSeComparanDosRealidadesDistintas() {
        var realidadParalelaA = espirituService.dominar(castiel.getId(), crowley.getId());
        var realidadParalelaB = espirituService.dominar(git.getId(), boo.getId());

        var comparacion = realidadService.compararRealidades(realidadParalelaA.getId(), realidadParalelaB.getId());

        assertEquals(comparacion.getRealidadA().getId(), realidadParalelaA.getId());
        assertEquals(comparacion.getRealidadB().getId(), realidadParalelaB.getId());
        assertEquals(0, comparacion.getCorrupcionA().getCorrupcionFinal());
        assertEquals(10, comparacion.getCorrupcionB().getCorrupcionFinal());
        assertEquals(1, comparacion.getCorrupcionA().getAngelesDominantes());
        assertEquals(0, comparacion.getCorrupcionA().getDemoniosDominantes());
        assertEquals(1, comparacion.getCorrupcionB().getAngelesDominantes());
        assertEquals(1, comparacion.getCorrupcionB().getDemoniosDominantes());
    }

    @Test
    void testRealidadACompararInexistente() {
        var realidadParalelaA = espirituService.dominar(castiel.getId(), crowley.getId());
        String idInexistente = "IdInexistente";

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.compararRealidades(realidadParalelaA.getId(), idInexistente);
        });
    }

    @Test
    void testRealidadComparadaInexistente() {
        String idInexistente = "IdInexistente";
        var realidadParalelaB = espirituService.dominar(castiel.getId(), crowley.getId());

        assertThrows(RealidadNoEncontradaException.class, () -> {
            realidadService.compararRealidades(idInexistente, realidadParalelaB.getId());
        });
    }

    @Test
    void testNoSePuedeCompararLaMismaRealidad() {
        var realidadParalelaA = espirituService.dominar(castiel.getId(), crowley.getId());

        var id = realidadParalelaA.getId();

        assertThrows(MismoIdException.class, () -> {
            realidadService.compararRealidades(id, id);
        });
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}