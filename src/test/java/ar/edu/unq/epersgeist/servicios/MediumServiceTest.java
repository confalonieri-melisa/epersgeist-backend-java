package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.exception.EspirituIncompatibleConUbicacionException;
import ar.edu.unq.epersgeist.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.exception.MediumNoEncontradoException;
import ar.edu.unq.epersgeist.testService.TestService;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Import(TestServiceConfig.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MediumServiceTest {
    @Autowired
    private MediumService mediumService;

    @Autowired
    private UbicacionService ubicacionService;

    @Autowired
    private EspirituService espirituService;

    @Autowired
    private TestService testService;

    private Medium lolo;
    private Medium olol;
    private Medium pancho;

    private Ubicacion dostrece;
    private Ubicacion desierto;
    private Ubicacion sesenta;

    private Espiritu boo;
    private Espiritu git;
    private Espiritu yokai;
    private Espiritu crowley;
    private Espiritu jellicent;

    @BeforeEach
    void prepare() {
        dostrece = new Cementerio("dostrece", 50);
        ubicacionService.crear(dostrece);

        desierto = new Santuario("desierto", 50);
        ubicacionService.crear(desierto);

        sesenta = new Santuario("sesenta", 40);
        ubicacionService.crear(sesenta);

        lolo = new Medium("Lolo", 100, 10, dostrece);
        mediumService.crear(lolo);
      
        olol = new Medium("Evil Lolo", 100, 2, dostrece);
        mediumService.crear(olol);
      
        pancho = new Medium("Pancho", 100, 25, desierto);
        mediumService.crear(pancho);

        boo = new Angelical("Boo", desierto);
        boo.setNivelDeConexion(10);
        espirituService.crear(boo);
      
        git = new Demoniaco("Git", desierto);
        git.setNivelDeConexion(10);
        espirituService.crear(git);

        yokai = new Demoniaco("Yokai", sesenta);
        espirituService.crear(yokai);

        crowley = new Demoniaco("Crowley", dostrece);
        espirituService.crear(crowley);

        jellicent = new Angelical("Jellicent", dostrece);
        espirituService.crear(jellicent);
    }

    @Test
    void testCrear() {
        Medium fabi = new Medium("Fabi", 100, 10, dostrece);

        Medium fabiPersistido = mediumService.crear(fabi);

        assertEquals("Fabi", fabiPersistido.getNombre());
    }

    @Test
    void testLanzaExcepcionAlPersistirSiManaMaxEsNegativo() {
        Medium fabi = new Medium("fabi", -100, 200, dostrece);

        assertThrows(DataIntegrityViolationException.class, () -> mediumService.crear(fabi));
    }

    @Test
    void testLanzaExcepcionAlPersistirSiManaEsNegativo() {
        Medium fabi = new Medium("fabi", 100, -100, dostrece);

        assertThrows(DataIntegrityViolationException.class, () -> mediumService.crear(fabi));
    }

    @Test
    void testLanzaExcepcionAlPersistirSiManaEsMayorAManaMax() {
        Medium fabi = new Medium("fabi", 100, 200, dostrece);

        assertThrows(DataIntegrityViolationException.class, () -> mediumService.crear(fabi));
    }

    @Test
    void testRecuperarMedium() {
        var loloPersistido = mediumService.recuperar(lolo.getId());

        assertEquals(lolo.getNombre(), loloPersistido.get().getNombre());
    }

    @Test
    void testRecuperarMediumInexistente() {
        Long id = (long) -1;
        var medium = mediumService.recuperar(id);

        assertTrue(medium.isEmpty());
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

        assertEquals(loloActualizado.get().getNombre(), lolo.getNombre());
    }

    @Test
    void testActualizarManaMedium() {
        lolo.setMana(45);
        mediumService.actualizar(lolo);

        var loloActualizado = mediumService.recuperar(lolo.getId());

        assertEquals(loloActualizado.get().getMana(), lolo.getMana());
    }

    @Test
    void testActualizarManaMaxMedium() {
        lolo.setManaMax(500);
        mediumService.actualizar(lolo);

        var loloActualizado = mediumService.recuperar(lolo.getId());

        assertEquals(loloActualizado.get().getManaMax(), lolo.getManaMax());
    }

    @Test
    void testActualizarMediumInexistente() {
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta);

        assertThrows(MediumNoEncontradoException.class, () ->
                mediumService.actualizar(ivar) );
    }

    @Test
    void testDescansarMediumEnCementerio() {
        mediumService.descansar(olol.getId());

        var ololDescansado = mediumService.recuperar(olol.getId()).get();

        assertEquals(27, ololDescansado.getMana());
    }

    @Test
    void testDescansarMediumEnSantuario() {
        mediumService.descansar(pancho.getId());
        var panchoDescansado = mediumService.recuperar(pancho.getId()).get();

        assertEquals(100, panchoDescansado.getMana());
    }

    @Test
    void testDescansarMediumConManaMax() {
        Medium fabi = new Medium("Fabi", 100, 100, dostrece);
        mediumService.crear(fabi);

        mediumService.descansar(fabi.getId());
        var fabiDescansado = mediumService.recuperar(fabi.getId()).get();

        assertEquals(100, fabiDescansado.getMana());
    }

    @Test
    void testDescansarEspiritusAlDescansarMediumEnSantuario() {
        espirituService.conectar(boo.getId(), pancho);
        espirituService.conectar(git.getId(), pancho);
        mediumService.descansar(pancho.getId());

        var booDescansado = espirituService.recuperar(boo.getId()).get();
        var gitDescansado = espirituService.recuperar(git.getId()).get();

        assertEquals(65, booDescansado.getNivelDeConexion());
        assertEquals(15, gitDescansado.getNivelDeConexion());
    }

    @Test
    void testDescansarEspiritusAlDescansarMediumEnCementerio() {
        espirituService.conectar(jellicent.getId(), lolo);
        espirituService.conectar(crowley.getId(), lolo);
        mediumService.descansar(lolo.getId());

        var jellicentDescansado = espirituService.recuperar(jellicent.getId()).get();
        var crowlyDescansado = espirituService.recuperar(crowley.getId()).get();

        assertEquals(2, jellicentDescansado.getNivelDeConexion());
        assertEquals(52, crowlyDescansado.getNivelDeConexion());
    }

    @Test
    void testMediumEnCementerioInvocaADemonioCorrectamente() {
        mediumService.invocar(lolo.getId() , yokai.getId());

        var loloActualizado = mediumService.recuperar(lolo.getId());
        var yokaiActualizado = espirituService.recuperar(yokai.getId());

        assertEquals(0, loloActualizado.get().getMana());
        assertEquals(lolo.getUbicacion().getNombre() , yokaiActualizado.get().getUbicacion().getNombre());
    }

    @Test
    void testMediumEnSantuarioInvocaAngelCorrectamente() {
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta);
        mediumService.crear(ivar);

        mediumService.invocar(ivar.getId() , boo.getId());

        var ivarActualizado = mediumService.recuperar(ivar.getId());
        var booActualizado = espirituService.recuperar(boo.getId());

        assertEquals(490, ivarActualizado.get().getMana());
        assertEquals(ivar.getUbicacion().getNombre() , booActualizado.get().getUbicacion().getNombre());
    }

    @Test
    void testMediumEnSantuarioInvocaADemonioYLanzaExcepcion() {
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta);
        mediumService.crear(ivar);

       assertThrows(EspirituIncompatibleConUbicacionException.class, () ->
               mediumService.invocar(ivar.getId() , yokai.getId()));
    }

    @Test
    void testMediumEnCementerioInvocaAAngelYLanzaExcepcion() {

        assertThrows(EspirituIncompatibleConUbicacionException.class, () ->
                mediumService.invocar(lolo.getId() , boo.getId()));
    }

    @Test
    void testSiUnMediumNoTieneSuficienteManaNoPuedeInvocar() {
        mediumService.invocar(olol.getId() , yokai.getId());

        var ololActualizado = mediumService.recuperar(olol.getId());
        var yokaiActualizado = espirituService.recuperar(yokai.getId());

        assertEquals(2, ololActualizado.get().getMana());
        assertNotEquals(olol.getUbicacion().getNombre() , yokaiActualizado.get().getUbicacion().getNombre());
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
        assertThrows(MediumNoEncontradoException.class, () ->
                mediumService.espiritus((long) -1));
    }

    @Test
    void testEliminarMediumConectadoAEspiritus() {
        espirituService.conectar(boo.getId(), pancho);
        mediumService.eliminar(pancho);

        var booPersistido = espirituService.recuperar(boo.getId());
        var panchoBorrado = mediumService.recuperar(pancho.getId());

        assertFalse(panchoBorrado.isPresent());
        assertTrue(booPersistido.isPresent());
        assertNull(booPersistido.get().getMedium());
    }

    @Test
    void testDeleteMediumInexistente() {
        int cantidadInicial = mediumService.recuperarTodos().size();
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta);

        assertThrows(MediumNoEncontradoException.class, () ->
                mediumService.eliminar(ivar));

        int cantidadFinal = mediumService.recuperarTodos().size();

        assertEquals(cantidadInicial, cantidadFinal);
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}