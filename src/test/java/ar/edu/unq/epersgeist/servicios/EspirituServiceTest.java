package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.exception.EspirituYMediumEnDistintasUbicacionesException;
import ar.edu.unq.epersgeist.exception.MediumConMuchoFlowException;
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
    private Medium lolo;
    private Medium olol;

    @BeforeEach
    void prepare() {
        coordenada1 = new Coordenada(10.0, 20.0);
        coordenada2 = new Coordenada(30.0, 40.0);
        coordenada3 = new Coordenada(30.0, -40.0);
        coordenadasDostrece = List.of(
                coordenada1, coordenada2, coordenada3
        );
        dostrece = new Cementerio("213", 70, coordenadasDostrece);
        ubicacionService.crear(dostrece);

        git = new Demoniaco("Octocat", dostrece, coordenada1);
        espirituService.crear(git);
        aziraphale = new Angelical("Aziraphale", dostrece, coordenada2);
        espirituService.crear(aziraphale);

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

        assertEquals(2, todosLosEspiritus.size());
        assertEquals("Aziraphale", todosLosEspiritus.get(0).getNombre());
        assertEquals("Octocat", todosLosEspiritus.get(1).getNombre());
    }

    @Test
    void testRecuperarTodosSinEspiritusPersistidos() {
        espirituService.eliminar(aziraphale);
        espirituService.eliminar(git);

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

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}
