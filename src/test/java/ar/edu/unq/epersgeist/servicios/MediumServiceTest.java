package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.modelo.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateEspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.hibernate.exception.ConstraintViolationException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MediumServiceTest {
    private MediumServiceImpl mediumService;
    private Medium lolo;
    private Medium olol;
    private Medium pancho;
    private Ubicacion dostrece;
    private Ubicacion desierto;
    private UbicacionServiceImpl ubicacionService;
    private EspirituServiceImpl espirituService;
    private Espiritu boo;
    private Espiritu git;
    private Espiritu yokai;
    private Espiritu crowley;
    private Ubicacion sesenta;

    @BeforeEach
    void prepare() {
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO(), new HibernateEspirituDAO());
        mediumService = new MediumServiceImpl(new HibernateMediumDAO(), new HibernateEspirituDAO());

        espirituService = new EspirituServiceImpl(new HibernateEspirituDAO());

        dostrece = new Ubicacion("dostrece");
        ubicacionService.crear(dostrece);

        desierto = new Ubicacion("desierto");
        ubicacionService.crear(desierto);

        sesenta = new Ubicacion("sesenta");
        ubicacionService.crear(sesenta);

        lolo = new Medium("Lolo", 100, 10, dostrece);
        mediumService.crear(lolo);
      
        olol = new Medium("Evil Lolo", 100, 2, dostrece);
        mediumService.crear(olol);
      
        pancho = new Medium("Pancho", 100, 10, desierto);
        mediumService.crear(pancho);

        boo = new Angelical("Boo", desierto);
        boo.setNivelDeConexion(5);
        espirituService.crear(boo);
      
        git = new Demoniaco("Git", desierto);
        git.setNivelDeConexion(98);
        espirituService.crear(git);

        yokai = new Demoniaco("Yokai", sesenta);
        espirituService.crear(yokai);

        crowley = new Demoniaco("Crowley", dostrece);
        espirituService.crear(crowley);
    }

    @Test
    void testCrear() {
        Medium fabi = new Medium("Fabi", 100, 10, dostrece);

        Medium fabiPersistido = mediumService.crear(fabi);

        assertEquals("Fabi", fabiPersistido.getNombre());

    }

//    @Test
//    void testLanzaExcepcionAlPersistirSiManaMaxEsNegativo() {
//        Medium fabi = new Medium("fabi", -100, 200, dostrece);
//
//        assertThrows(ConstraintViolationException.class, () -> mediumService.crear(fabi));
//    }
//
//    @Test
//    void testLanzaExcepcionAlPersistirSiManaEsNegativo() {
//        Medium fabi = new Medium("fabi", 100, -100, dostrece);
//
//        assertThrows(ConstraintViolationException.class, () -> mediumService.crear(fabi));
//    }
//
//    @Test
//    void testLanzaExcepcionAlPersistirSiManaEsMayorAManaMax() {
//        Medium fabi = new Medium("fabi", 100, 200, dostrece);
//
//        assertThrows(ConstraintViolationException.class, () -> mediumService.crear(fabi));
//    }

    @Test
    void testRecuperarMedium() {
        var loloPersistido = mediumService.recuperar(lolo.getId());

        assertEquals(lolo.getNombre(), loloPersistido.getNombre());

    }

    @Test
    void testRecuperarMediumInexistente() {
        Long id = (long) -1;
        var medium = mediumService.recuperar(id);

        assertNull(medium);
    }

    @Test
    void testRecuperarTodosLosMediumsXOrdenAlfabetico() {
        var todosLosMediums = mediumService.recuperarTodos();

        assertEquals(3, todosLosMediums.size());
        assertEquals("Evil Lolo", todosLosMediums.get(0).getNombre());
        assertEquals("Lolo", todosLosMediums.get(1).getNombre());
        assertEquals("Pancho", todosLosMediums.get(2).getNombre());
    }

    @Test
    void testRecuperarTodosSinMediumsPersistidos() {
        mediumService.eliminar(lolo);
        mediumService.eliminar(olol);
        mediumService.eliminar(pancho);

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

        assertEquals(17, ololActualizado.getMana());
    }

    @Test
    void testDescansarMediumConManaMax() {
        Medium fabi = new Medium("Fabi", 100, 90, dostrece);
        mediumService.crear(fabi);

        mediumService.descansar(fabi.getId());
        var fabiPersistido = mediumService.recuperar(fabi.getId());

        assertEquals(100, fabiPersistido.getMana());
    }

    @Test
    void testDescansarEspiritusAlDescansarMedium() {
        espirituService.conectar(boo.getId(), pancho);
        espirituService.conectar(git.getId(), pancho);
        mediumService.descansar(pancho.getId());

        var panchoDescansado = mediumService.recuperar(pancho.getId());
        var booDescansado = espirituService.recuperar(boo.getId());
        var gitDescansado = espirituService.recuperar(git.getId());

        assertEquals(25, panchoDescansado.getMana());
        assertEquals(12, booDescansado.getNivelDeConexion());
        assertEquals(100, gitDescansado.getNivelDeConexion());
    }
    
     @Test
     void testMediumInvocaAEspirituCorrectamente() {
        mediumService.invocar(lolo.getId() , yokai.getId());

        var loloActualizado = mediumService.recuperar(lolo.getId());
        var yokaiActualizado = espirituService.recuperar(yokai.getId());

        assertEquals(0, loloActualizado.getMana());
        assertEquals(lolo.getUbicacion().getNombre() , yokaiActualizado.getUbicacion().getNombre());
    }

    @Test
    void testSiUnMediumNoTieneSuficienteManaNoPuedeInvocar() {
        mediumService.invocar(olol.getId() , yokai.getId());

        var ololActualizado = mediumService.recuperar(olol.getId());
        var yokaiActualizado = espirituService.recuperar(yokai.getId());

        assertEquals(2, ololActualizado.getMana());
        assertNotEquals(olol.getUbicacion().getNombre() , yokaiActualizado.getUbicacion().getNombre());
    }

    @Test
    void testSeLanzaUnaExcepcionSiElEspirituAInvocarNoEstaLibre() {
        mediumService.invocar(lolo.getId() , yokai.getId());
        espirituService.conectar(yokai.getId(), lolo);

        assertThrows(EspirituNoLibreException.class, () ->
                mediumService.invocar(olol.getId(), yokai.getId()));
    }

    @Test
    void testRecuperarLosEspiritusDeUnMedium() {
        espirituService.conectar(crowley.getId(), olol);

        List<Espiritu> espiritusDeOlol = mediumService.espiritus(olol.getId());

        assertEquals(1, espiritusDeOlol.size());
        assertEquals("Crowley", espiritusDeOlol.getFirst().getNombre());
    }

    @Test
    void testRecuperarLosEspiritusDeUnMediumSinConexiones() {

        List<Espiritu> espiritusDeLolo = mediumService.espiritus(lolo.getId());

        assertTrue(espiritusDeLolo.isEmpty());
    }

    @Test
    void testRecuperarLosEspiritusDeUnMediumInexistente() {

        List<Espiritu> espiritus = mediumService.espiritus((long) -1);

        assertTrue(espiritus.isEmpty());

    }

    @Test
    void testEliminarMediumConectadoAEspiritus() {
        espirituService.conectar(crowley.getId(), olol);
        mediumService.eliminar(olol);

        Espiritu crowleyPersistido = espirituService.recuperar(crowley.getId());
        var ololBorrado = mediumService.recuperar(olol.getId());

        assertNull(ololBorrado);
        assertEquals("Crowley", crowleyPersistido.getNombre());
    }

    @AfterEach
    void cleanUp() {
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}




