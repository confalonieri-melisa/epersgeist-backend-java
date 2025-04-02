package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MediumServiceTest {
    private MediumServiceImpl service;
    private Medium lolo;
    private Medium olol;

    @BeforeEach
    void prepare() {
        service = new MediumServiceImpl(new HibernateMediumDAO());
        lolo = new Medium("Lolo", 100, 10);
        service.crear(lolo);
        olol = new Medium("Evil Lolo", 100, 10);
        service.crear(olol);
    }

    @Test
    void testCrear() {
        Medium fabi = new Medium("Fabi", 100, 10);

        Medium fabiPersistido = service.crear(fabi);

        assertEquals("Fabi", fabiPersistido.getNombre());

    }

    @Test
    void testRecuperarTodosLosMediumsXOrdenAlfabetico() {
        var todosLosMediums = service.recuperarTodos();

        assertEquals(2, todosLosMediums.size());
        assertEquals("Evil Lolo", todosLosMediums.get(0).getNombre());
        assertEquals("Lolo", todosLosMediums.get(1).getNombre());
    }

    @Test
    void testRecuperarTodosSinMediumsPersistidos() {
        service.eliminar(lolo);
        service.eliminar(olol);

        var todosLosMediums = service.recuperarTodos();

        assertTrue(todosLosMediums.isEmpty());
    }

    @AfterEach
    void cleanUp() {

        service.eliminarTodos();
    }
}




