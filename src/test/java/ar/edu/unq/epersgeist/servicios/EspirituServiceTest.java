package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.*;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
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

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(TestServiceConfig.class)
public class EspirituServiceTest {
    @Autowired
    private EspirituService espirituService;

    @Autowired
    private UbicacionService ubicacionService;

    @Autowired
    private MediumService mediumService;

    @Autowired
    private TestServiceImpl testService;

    private Ubicacion dostrece;
    private List<Coordenada> coordenadasDostrece;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;
    private Demoniaco git;
    private Angelical aziraphale;
    private Angelical castiel;
    private Demoniaco crowley;
    private Medium lolo;
    private Medium olol;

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

        git = new Demoniaco("Octocat", dostrece, coordenada1);
        espirituService.crear(git);
        aziraphale = new Angelical("Aziraphale", dostrece, coordenada2);
        espirituService.crear(aziraphale);
        crowley = new Demoniaco("Crowley", dostrece, coordenada2);
        espirituService.crear(crowley);
        castiel = new Angelical("Castiel", dostrece, coordenada3);
        espirituService.crear(castiel);

        lolo = new Medium("Lolo", 100, 10, dostrece, coordenada3);
        mediumService.crear(lolo);
        olol = new Medium("Evil Lolo", 100, 10, dostrece, coordenada3);
        mediumService.crear(olol);
    }

    @Test
    void testCrearEspiritu() {
        Demoniaco gastly = new Demoniaco("Gastly", dostrece, coordenada2);
        var gastlyPersistido = espirituService.crear(gastly);

        assertEquals(gastly.getNombre(), gastlyPersistido.getNombre());
    }

    @Test
    void crearEspirituConCoordenadaFueraDeSuUbicacionFalla() {
        var coordOut = new Coordenada(-40.0, -10.0);

        var querubin = new Angelical("Querubín", dostrece, coordOut);

        assertThrows(CoordenadaFueraDeUbicacionException.class, () -> espirituService.crear(querubin));
    }

    @Test
    void testDeleteEspiritu() {
        Demoniaco gastly = new Demoniaco("Gastly", dostrece, coordenada2);
        var gastlyPersistido = espirituService.crear(gastly);

        espirituService.eliminar(gastlyPersistido);

        var gastlyEliminado = espirituService.recuperar(gastlyPersistido.getId());
        assertTrue(gastlyEliminado.isEmpty());
    }

    @Test
    void testDeleteEspirituInexistente() {
        int cantidadInicial = espirituService.recuperarTodos().size();
        Demoniaco gastly = new Demoniaco("Gastly", dostrece, coordenada2);

        assertThrows(EspirituNoEncontradoException.class, () ->
                espirituService.eliminar(gastly));

        int cantidadFinal = espirituService.recuperarTodos().size();

        assertEquals(cantidadInicial, cantidadFinal);
    }

    @Test
    void testRecuperarEspirituExistente() {
        var aziraphalePersistido = espirituService.recuperar(aziraphale.getId());

        assertEquals(aziraphale.getNombre(), aziraphalePersistido.get().getNombre());
    }

    @Test
    void testRecuperarEspirituInexistente() {
        Long id = (long) -1;
        var espiritu = espirituService.recuperar(id);

        assertTrue(espiritu.isEmpty());
    }

    @Test
    void testActualizarNombreEspiritu() {
        git.setNombre("Git maldito");
        espirituService.actualizar(git);

        var gitActualizado = espirituService.recuperar(git.getId());

        assertEquals(gitActualizado.get().getNombre(), git.getNombre());
    }

    @Test
    void testActualizarNivelDeConexionEspiritu() {
        git.setNivelDeConexion(99);
        espirituService.actualizar(git);

        var gitActualizado = espirituService.recuperar(git.getId());

        assertEquals(gitActualizado.get().getNivelDeConexion(), git.getNivelDeConexion());
    }

    @Test
    void testActualizarEspirituInexistente() {
        Demoniaco gastly = new Demoniaco("Gastly", dostrece, coordenada3);

        assertThrows(EspirituNoEncontradoException.class, () ->
            espirituService.actualizar(gastly) );
    }

    @Test
    void testRecuperarTodosLosEspiritusXOrdenAlfabetico() {
        var todosLosEspiritus = espirituService.recuperarTodos();

        assertEquals(4, todosLosEspiritus.size());
        assertEquals("Aziraphale", todosLosEspiritus.get(0).getNombre());
        assertEquals("Castiel", todosLosEspiritus.get(1).getNombre());
        assertEquals("Crowley", todosLosEspiritus.get(2).getNombre());
        assertEquals("Octocat", todosLosEspiritus.get(3).getNombre());
    }

    @Test
    void testRecuperarTodosSinEspiritusPersistidos() {
        espirituService.eliminar(aziraphale);
        espirituService.eliminar(git);
        espirituService.eliminar(castiel);
        espirituService.eliminar(crowley);

        var todosLosEspiritus = espirituService.recuperarTodos();

        assertTrue(todosLosEspiritus.isEmpty());
    }

    @Test
    void testConectarEspiritu(){
        espirituService.conectar(aziraphale.getId(), lolo);

        Espiritu azActualizado = lolo.getEspiritus().iterator().next();

        assertEquals(2, azActualizado.getNivelDeConexion());
        assertSame(lolo, azActualizado.getMedium());
    }

    @Test
    void testConectarAEspirituNoLibreYFalla(){
        espirituService.conectar(aziraphale.getId(), lolo);

        assertThrows(EspirituNoLibreException.class, () ->
                espirituService.conectar(aziraphale.getId(), olol));
    }

    @Test
    void testConectarAEspirituEnDistintaUbicacionYFalla(){
        var coordenadasOf77 = List.of(new Coordenada(1.0, 2.0),
                                      new Coordenada(3.0, 4.0),
                                      new Coordenada(3.0, -4.0));
        var of77 = new Santuario("of77", 80, coordenadasOf77);
        ubicacionService.crear(of77);

        Demoniaco gengar = new Demoniaco("Gengar", of77, new Coordenada(3.0, -4.0));
        espirituService.crear(gengar);

        assertThrows(EspirituYMediumEnDistintasUbicacionesException.class, () ->
                espirituService.conectar(gengar.getId(), olol));
    }

    @Test
    void testConectarAEspirituConMediumConMuchoManaYFAlla(){
        var fabi = new Medium("Fabi", 600, 520, dostrece, coordenada3);
        mediumService.crear(fabi);

        assertThrows(MediumConMuchoFlowException.class, () ->
                espirituService.conectar(aziraphale.getId(), fabi));
    }

    @Test
    void testEliminarEspirituConectadoAUnMedium() {
        espirituService.conectar(aziraphale.getId(), lolo);

        int cantDeEspiritusPrevia = lolo.getEspiritus().size();

        espirituService.eliminar(aziraphale);

        var aziraphaleBorrado = espirituService.recuperar(aziraphale.getId());
        Optional<Medium> loloPersistido = mediumService.recuperar(lolo.getId());
        var espiritusDeLolo = mediumService.espiritus(lolo.getId());

        assertTrue(aziraphaleBorrado.isEmpty());
        assertEquals("Lolo", loloPersistido.get().getNombre());
        assertEquals(1, cantDeEspiritusPrevia);
        assertEquals(0, espiritusDeLolo.size());
    }

    @Test
    void testDominarEspirituExitosamente() {
        espirituService.dominar(castiel.getId(), crowley.getId());
        Optional<Espiritu> crowleyActualizado = espirituService.recuperar(crowley.getId());

        assertEquals(crowleyActualizado.get().getDominante().getId(), castiel.getId());
    }

    @Test
    void testDominarEspirituConMedium(){
        espirituService.conectar(castiel.getId(), lolo);
        assertThrows(EspirituNoLibreException.class, () ->
                espirituService.dominar(aziraphale.getId(), castiel.getId()));
    }

    @Test
    void testDominarEspirituMuyCercano() {
        assertThrows(EspirituFueraDeRangoException.class, () ->
                espirituService.dominar(aziraphale.getId(), crowley.getId()));
    }

    @Test
    void testDominarEspirituMuyLejano() {
        assertThrows(EspirituFueraDeRangoException.class, () ->
                espirituService.dominar(git.getId(), aziraphale.getId()));
    }

    @Test
    void testDominarEspirituDominado() {
        espirituService.dominar(crowley.getId(), castiel.getId());
        assertThrows(EspirituNoLibreException.class, () ->
                espirituService.dominar(aziraphale.getId(), castiel.getId()));

    }

    @Test
    void testDominarEspirituQueTeDomina(){
        espirituService.dominar(castiel.getId(), crowley.getId());
        assertThrows(DominarRecursivoException.class, () ->
                espirituService.dominar(crowley.getId(), castiel.getId()));

    }

    @Test
    void testConectarEspirituDominado() {
        espirituService.dominar(castiel.getId(), crowley.getId());
        assertThrows(EspirituNoLibreException.class, () ->
                espirituService.conectar(crowley.getId(), lolo));
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}