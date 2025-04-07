package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateEspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MediumServiceTest {
    private MediumServiceImpl mediumService;
    private Medium lolo;
    private Medium olol;
    private Ubicacion dostrece;
    private UbicacionServiceImpl ubicacionService;
    private EspirituServiceImpl espirituService;

    @BeforeEach
    void prepare() {
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO());
        mediumService = new MediumServiceImpl(new HibernateMediumDAO());
        espirituService = new EspirituServiceImpl(new HibernateEspirituDAO());

        dostrece = new Ubicacion("dostrece");
        ubicacionService.crear(dostrece);

        lolo = new Medium("Lolo", 100, 10, dostrece);
        mediumService.crear(lolo);
        olol = new Medium("Evil Lolo", 100, 10, dostrece);
        mediumService.crear(olol);

    }

    @Test
    void testCrear() {
        Medium fabi = new Medium("Fabi", 100, 10, dostrece);

        Medium fabiPersistido = mediumService.crear(fabi);

        assertEquals("Fabi", fabiPersistido.getNombre());

    }

    @Test
    void testRecuperar() {
        var loloPersistido = mediumService.recuperar(lolo.getId());

        assertEquals(lolo.getNombre(), loloPersistido.getNombre());

    }

    @Test
    void testRecuperarTodosLosMediumsXOrdenAlfabetico() {
        var todosLosMediums = mediumService.recuperarTodos();

        assertEquals(2, todosLosMediums.size());
        assertEquals("Evil Lolo", todosLosMediums.get(0).getNombre());
        assertEquals("Lolo", todosLosMediums.get(1).getNombre());
    }

    @Test
    void testRecuperarTodosSinMediumsPersistidos() {
        mediumService.eliminar(lolo);
        mediumService.eliminar(olol);

        var todosLosMediums = mediumService.recuperarTodos();

        assertTrue(todosLosMediums.isEmpty());
    }

    @Test
    void testActualizarNombreMedium() {
        lolo.setNombre("Evil Lolo");
        mediumService.actualizar(lolo);

        var loloActualizado = mediumService.recuperar(lolo.getId());

        assertEquals(loloActualizado.getNombre(), lolo.getNombre());
    }

    @Test
    void testActualizarManaMedium() {
        lolo.setMana(45);
        mediumService.actualizar(lolo);

        var loloActualizado = mediumService.recuperar(lolo.getId());

        assertEquals(loloActualizado.getMana(), lolo.getMana());
    }

    @Test
    void testActualizarManaMaxMedium() {
        lolo.setManaMax(500);
        mediumService.actualizar(lolo);

        var loloActualizado = mediumService.recuperar(lolo.getId());

        assertEquals(loloActualizado.getManaMax(), lolo.getManaMax());
    }

    @Test
    void testActualizarUbicacionMedium() {
        var ubicacion = new Ubicacion("of77");
        ubicacionService.crear(ubicacion);
        olol.setUbicacion(ubicacion);
        mediumService.actualizar(olol);

        var ololActualizado = mediumService.recuperar(olol.getId());

        assertEquals(ololActualizado.getUbicacion().getNombre(), olol.getUbicacion().getNombre());
    }

    @Test
    void testDescansarMedium() {
        mediumService.descansar(olol.getId());

        var ololActualizado = mediumService.recuperar(olol.getId());

        assertEquals(25, ololActualizado.getMana());
    }

    @Test
    void testDescansarMediumConManaMax() {
        olol.setMana(90);
        mediumService.actualizar(olol);
        mediumService.descansar(olol.getId());

        var ololActualizado = mediumService.recuperar(olol.getId());

        assertEquals(100, ololActualizado.getMana());
    }

    @Test
    void testAumentarConexionesMedium() {
        Espiritu boo = new Angelical("Boo", 0, dostrece);
        Espiritu git = new Demoniaco("Git", 5, dostrece);
        espirituService.crear(boo);
        espirituService.crear(git);
        espirituService.conectar(boo.getId(),lolo);
        espirituService.conectar(git.getId(),lolo);
        mediumService.actualizar(lolo);
        mediumService.descansar(lolo.getId());

        var loloDescansado = mediumService.recuperar(lolo.getId());
        var booPostDescanso = espirituService.recuperar(boo.getId());
        var gitPostDescanso = espirituService.recuperar(git.getId());

        assertEquals(2, loloDescansado.getEspiritus().size());
        assertEquals(7, booPostDescanso.getNivelDeConexion());
        assertEquals(12, gitPostDescanso.getNivelDeConexion());
    }

    @AfterEach
    void cleanUp() {
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}




