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

    private Ubicacion wildePersistido;

    @BeforeEach
    void prepare() {
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO());
        espirituService = new EspirituServiceImpl (new HibernateEspirituDAO());
        Ubicacion wilde = new Ubicacion("Wilde");
        wildePersistido = ubicacionService.crear(wilde);
    }

    @Test
    void testCrearEspiritu() {

        Espiritu git = new Demoniaco("Octocat", wildePersistido);
        var gitPersistido = espirituService.crear(git);

        assertEquals(git.getNombre(), gitPersistido.getNombre());
    }

//    @Test
//    void testDeleteEspiritu() {
//
//        Espiritu git = new Demoniaco("Octocat", wildePersistido);
//        var gitPersistido = espirituService.crear(git);
//
//        espirituService.eliminar(gitPersistido);
//
//        //asssert que recuperar da null
//    }
//
//    @AfterEach
//    void cleanUp() {
//        ubicacionService.eliminarTodos();
//        espirituService.eliminarTodos();
//    }


/*    private EspirituDAO dao = new JDBCEspirituDAO();
    private EspirituService service = new EspirituServiceImpl(dao);
    private Espiritu casper;
    private Espiritu boo;

    @BeforeEach
    void crearModelo() {
        casper = new Espiritu("fantasma", 100, "casper");
        boo = new Espiritu("8bits", "boo");
        service.crear(casper);
        service.crear(boo);
    }

    @Test
    void testCrearYBorrarEspiritu() {
        Espiritu fantasmaDeLaOpera = new Espiritu("fantasma", 50, "fantasmaDeLaOpera");
        service.crear(fantasmaDeLaOpera);

        var fantasmaDeLaOperaPersistido = service.recuperar(fantasmaDeLaOpera.getId());

        assertEquals(fantasmaDeLaOpera.getNombre(), fantasmaDeLaOperaPersistido.getNombre());

        service.eliminar(fantasmaDeLaOpera.getId());

        assertEquals(null, service.recuperar(fantasmaDeLaOpera.getId()));
    }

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
    void testRecuperarTodosSinEspiritusPersistidos() {
        service.eliminar(casper.getId());
        service.eliminar(boo.getId());

        var todosLosEspiritus = service.recuperarTodos();

        assertTrue(todosLosEspiritus.isEmpty());
    }

    @Test
    void testRecuperarTodosYLosDEvuelveOrdenadosAlfabeticamente() {
        var todosLosEspiritus = service.recuperarTodos();

        assertEquals(2, todosLosEspiritus.size());
        assertEquals("boo", todosLosEspiritus.get(0).getNombre());
        assertEquals("casper", todosLosEspiritus.get(1).getNombre());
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

    @AfterEach
     void eliminarModelo() {
        service.eliminar(casper.getId());
        service.eliminar(boo.getId());
    }
*/
}
