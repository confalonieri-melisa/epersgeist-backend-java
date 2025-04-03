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

    //@Test
    //void testActualizarNombreMedium() {
    //    lolo.setNombre("Evil Lolo");
    //    mediumService.actualizar(lolo);

    //    var loloActualizado = espirituService.recuperar(lolo.getId());

    //    assertEquals(loloActualizado.getNombre(), lolo.getNombre());
    //}

    //@Test
    //void testActualizarManaMedium() {
    //    lolo.setMana(45);
    //    mediumService.actualizar(lolo);

    //    var loloActualizado = espirituService.recuperar(lolo.getId());

    //    assertEquals(loloActualizado.getMana(), lolo.getMana());
    //}

    //@Test
    //void testActualizarManaMaxMedium() {
    //    lolo.setManaMax(500);
    //    mediumService.actualizar(lolo);

    //    var loloActualizado = espirituService.recuperar(lolo.getId());

    //    assertEquals(loloActualizado.getManaMax(), lolo.getManaMax());
    //}

    //@Test
    //void testActualizarUbicacionMedium() {
    //    var ubicacion = new Ubicacion("of77");
    //    ubicacionService.crear(ubicacion);
    //    olol.setUbicacion(ubicacion);
    //    mediumService.actualizar(olol);

    //    var ololActualizado = espirituService.recuperar(olol.getId());

    //    assertEquals(ololActualizado.getUbicacion().getNombre(), olol.getUbicacion().getNombre());
    //}

    //@Test
    //void testActualizarMediumInexistente() {
    //    var mediumInexistente = new Medium("Inexistente", dostrece);
    //    mediumInexistente.setId(9999);

    //    assertThrows(InexistenteException.class, () -> mediumService.actualizar(mediumInexistente));
    //}

    @AfterEach
    void cleanUp() {
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}




