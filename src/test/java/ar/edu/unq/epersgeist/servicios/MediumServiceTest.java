package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MediumServiceTest {
    private MediumServiceImpl mediumService;
    private Medium lolo;
    private Medium olol;
    private Ubicacion dostrece;
    private UbicacionServiceImpl ubicacionService;

    @BeforeEach
    void prepare() {
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO());
        mediumService = new MediumServiceImpl(new HibernateMediumDAO());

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

    @AfterEach
    void cleanUp() {
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}




