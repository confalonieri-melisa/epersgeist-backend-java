package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateEspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EspirituServiceTest {

    private EspirituService espirituService;
    private UbicacionService ubicacionService;

    private Ubicacion dostrece;
    private Demoniaco git;
    private Angelical aziraphale;

    @BeforeEach
    void prepare() {
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO());
        espirituService = new EspirituServiceImpl (new HibernateEspirituDAO());

        dostrece = new Ubicacion("213");
        ubicacionService.crear(dostrece);

        git = new Demoniaco("Octocat", dostrece);
        espirituService.crear(git);
        aziraphale = new Angelical("Aziraphale", dostrece);
        espirituService.crear(aziraphale);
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

        //asssert que recuperar da null
    }

    @Test
    void testRecuperarEspirituExistente() {
        var aziraphalePersistido = espirituService.recuperar(aziraphale.getId());

        assertEquals(aziraphale.getNombre(), aziraphalePersistido.getNombre());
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

    //@Test
    //void testActualizarNombreEspiritu() {
    //    git.setNombre("Git maldito");
    //    espirituService.actualizar(git);

    //    var gitActualizado = espirituService.recuperar(git.getId());

    //    assertEquals(gitActualizado.getNombre(), git.getNombre());
    //}

    //@Test
    //void testActualizarUbicacionEspiritu() {
    //    var nuevaUbicacion = new Ubicacion("of77");
    //    ubicacionService.crear(nuevaUbicacion);

    //    git.setUbicacion(nuevaUbicacion);
    //    espirituService.actualizar(git);

    //    var gitActualizado = espirituService.recuperar(git.getId());

    //    assertEquals(gitActualizado.getUbicacion().getNombre(), git.getUbicacion().getNombre());
    //}


    //@Test
    //void testActualizarNivelDeConexionEspiritu() {
    //    git.setNivelDeConexion(99);
    //    espirituService.actualizar(git);

    //    var gitActualizado = espirituService.recuperar(git.getId());

    //    assertEquals(gitActualizado.getNivelDeConexion(), git.getNivelDeConexion());
    //}

    //@Test
    //void testActualizarEspirituInexistente() {
    //    var espirituInexistente = new Demoniaco("Inexistente", dostrece);
    //    espirituInexistente.setId(9999);

    //    assertThrows(InexistenteException.class, () -> espirituService.actualizar(espirituInexistente));
    //}

    //@Test
    //void testActualizarEspirituNoFuncionaPorNivelDeConexionInvalido() {
    //    git.setNivelDeConexion(105);

    //    assertThrows(ConexionInvalidaException.class, () -> espirituService.actualizar(git));
    //}

    @AfterEach
    void cleanUp() {

        espirituService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }


/*
    @Test
    void testRecuperarConConexionSeteada() {
        var casperPersistido = service.recuperar(casper.getId());

        assertEquals(casper.getId(), casperPersistido.getId());
        assertEquals(casper.getNombre(), casperPersistido.getNombre());
        assertEquals(casper.getNivelDeConexion(), casperPersistido.getNivelDeConexion());
        assertEquals(casper.getTipo(), casperPersistido.getTipo());
    }

    @Test
    void testRecuperarEspirituSinConexionYELNivelSeaCeroXDefault() {
        var booPersistido = service.recuperar(boo.getId());

        assertEquals(boo.getNivelDeConexion(), 0);
        assertEquals(booPersistido.getNivelDeConexion(), 0);
    }

    @Test
    void testConectarConMediumYActualizar() {
        Medium lolo = new Medium("lolo", 10, 5);

        assertTrue(lolo.getEspiritus().isEmpty());

        service.conectar(boo.getId(), lolo);

        var booPersistido = service.recuperar(boo.getId());

        assertEquals(10, booPersistido.getNivelDeConexion());
        assertEquals(1, lolo.getEspiritus().size());

        var fantasmaDeLolo = lolo.getEspiritus().stream().findFirst().get().getNombre();

        assertEquals("boo", fantasmaDeLolo);
    }

    @Test
    void testConectarConMediumFallaYNoSeActualiza() {
        Medium lolo = new Medium("lolo", 10, 5);

        var exceptionLimiteConexion = assertThrows(RuntimeException.class, () -> service.conectar(casper.getId(), lolo));
        var mensajeError = "El espíritu [" + casper.getNombre() + "] no puede conectarse porque alcanzó su límite de conexión";
        assertTrue(exceptionLimiteConexion.getMessage().contains(mensajeError));

        var casperPersistido = service.recuperar(casper.getId());

        assertEquals(100, casperPersistido.getNivelDeConexion());
        assertTrue(lolo.getEspiritus().isEmpty());
    }

*/
}
