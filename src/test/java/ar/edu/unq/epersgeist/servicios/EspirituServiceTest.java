package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.modelo.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.modelo.exception.EspirituYMediumEnDistintasUbicacionesException;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateEspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EspirituServiceTest {

    private EspirituService espirituService;
    private UbicacionService ubicacionService;
    private MediumService mediumService;

    private Ubicacion dostrece;
    private Demoniaco git;
    private Angelical aziraphale;
    private Medium lolo;
    private Medium olol;

    @BeforeEach
    void prepare() {
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO(), new HibernateEspirituDAO());
        espirituService = new EspirituServiceImpl (new HibernateEspirituDAO());
        mediumService =  new MediumServiceImpl(new HibernateMediumDAO(), new HibernateEspirituDAO());

        dostrece = new Ubicacion("213");
        ubicacionService.crear(dostrece);

        git = new Demoniaco("Octocat", dostrece);
        espirituService.crear(git);
        aziraphale = new Angelical("Aziraphale", dostrece);
        espirituService.crear(aziraphale);

        lolo = new Medium("Lolo", 100, 10, dostrece);
        mediumService.crear(lolo);
        olol = new Medium("Evil Lolo", 100, 10, dostrece);
        mediumService.crear(olol);
    }

    @Test
    void testCrearEspiritu() {
        Demoniaco gastly = new Demoniaco("Gastly", dostrece);
        var gastlyPersistido = espirituService.crear(gastly);

        assertEquals(gastly.getNombre(), gastlyPersistido.getNombre());
    }

    @Test
    void testDeleteEspiritu() {
        Demoniaco gastly = new Demoniaco("Gastly", dostrece);
        var gastlyPersistido = espirituService.crear(gastly);

        espirituService.eliminar(gastlyPersistido);

        var gastlyEliminado = espirituService.recuperar(gastlyPersistido.getId());
        assertNull(gastlyEliminado);
    }

    @Test
    void testRecuperarEspirituExistente() {
        var aziraphalePersistido = espirituService.recuperar(aziraphale.getId());

        assertEquals(aziraphale.getNombre(), aziraphalePersistido.getNombre());
    }

    @Test
    void testRecuperarEspirituInexistente() {
        Long id = (long) -1;
        var espiritu = espirituService.recuperar(id);

        assertNull(espiritu);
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
    void testActualizarNombreEspiritu() {
        git.setNombre("Git maldito");
        espirituService.actualizar(git);

        var gitActualizado = espirituService.recuperar(git.getId());

        assertEquals(gitActualizado.getNombre(), git.getNombre());
    }

    @Test
    void testActualizarUbicacionEspiritu() {
        var nuevaUbicacion = new Ubicacion("of77");
        ubicacionService.crear(nuevaUbicacion);

        git.setUbicacion(nuevaUbicacion);
        espirituService.actualizar(git);

        var gitActualizado = espirituService.recuperar(git.getId());

        assertEquals(gitActualizado.getUbicacion().getNombre(), git.getUbicacion().getNombre());
    }

    @Test
    void testActualizarNivelDeConexionEspiritu() {
        git.setNivelDeConexion(99);
        espirituService.actualizar(git);

        var gitActualizado = espirituService.recuperar(git.getId());

        assertEquals(gitActualizado.getNivelDeConexion(), git.getNivelDeConexion());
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
        var of77 = new Ubicacion("of77");
        ubicacionService.crear(of77);

        Demoniaco gengar = new Demoniaco("Gengar", of77);
        espirituService.crear(gengar);

        assertThrows(EspirituYMediumEnDistintasUbicacionesException.class, () ->
                espirituService.conectar(gengar.getId(), olol));
    }

    @Test
    void testEliminarEspirituConectadoAUnMedium() {
        espirituService.conectar(aziraphale.getId(), lolo);

        int cantDeEspiritusPrevia = lolo.getEspiritus().size();

        espirituService.eliminar(aziraphale);

        var aziraphaleBorrado = espirituService.recuperar(aziraphale.getId());
        Medium loloPersistido = mediumService.recuperar(lolo.getId());
        var espiritusDeLolo = mediumService.espiritus(lolo.getId());

        assertNull(aziraphaleBorrado);
        assertEquals("Lolo", loloPersistido.getNombre());
        assertEquals(1, cantDeEspiritusPrevia);
        assertEquals(0, espiritusDeLolo.size());
    }

    @AfterEach
    void cleanUp() {
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }

}
