package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.*;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Santuario;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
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
    private Medium fabi;

    private Ubicacion dostrece;
    private List<Coordenada> coordenadasDostrece;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;

    private Ubicacion desierto;
    private List<Coordenada> coordenadasDesierto;
    private Coordenada coordenada4;
    private Coordenada coordenada5;
    private Coordenada coordenada6;

    private Ubicacion sesenta;
    private List<Coordenada> coordenadasSesenta;
    private Coordenada coordenada7;
    private Coordenada coordenada8;
    private Coordenada coordenada9;

    private Ubicacion unqui;
    private List<Coordenada> coordenadasUnqui;
    private Coordenada coordenadaunq1;
    private Coordenada coordenadaunq2;
    private Coordenada coordenadaunq3;
    private Coordenada coordenadaunq4;

    private Ubicacion plazaDelMaestro;
    private List<Coordenada> coordenadasPlaza;
    private Coordenada coordenadaplaza1;
    private Coordenada coordenadaplaza2;
    private Coordenada coordenadaplaza3;
    private Coordenada coordenadaplaza4;

    private Ubicacion vaticano;
    private List<Coordenada> coordenadasVat;
    private Coordenada coordenadaVat1;
    private Coordenada coordenadaVat2;
    private Coordenada coordenadaVat3;

    private Espiritu boo;
    private Espiritu git;
    private Espiritu yokai;
    private Espiritu crowley;
    private Espiritu jellicent;
    private Espiritu casper;
    private Espiritu querubin;

    @BeforeEach
    void prepare() {
        coordenada1 = new Coordenada(-58.280063878683606,-34.70731893755611);
        coordenada2 = new Coordenada(-58.27969525236199,-34.70765621547611);
        coordenada3 = new Coordenada(-58.279480741000285, -34.70750726549795);
        coordenadasDostrece = List.of(
                coordenada1, coordenada2, coordenada3
        );
        dostrece = new Cementerio("dostrece", 50, coordenadasDostrece);
        ubicacionService.crear(dostrece);

        coordenada4 = new Coordenada(-58.28157880497743,-34.705496623890724);
        coordenada5 = new Coordenada(-58.28221714620908,-34.70636594120422);
        coordenada6 = new Coordenada(-58.280437528230934,-34.706206920427405);
        coordenadasDesierto = List.of(
                coordenada4, coordenada5, coordenada6
        );
        desierto = new Santuario("desierto", 50, coordenadasDesierto);
        ubicacionService.crear(desierto);

        coordenada7 = new Coordenada(-58.282846981380715,-34.707784469468436);
        coordenada8 = new Coordenada(-58.28239010228698,-34.70848734713954);
        coordenada9 = new Coordenada(-58.281254431395524,-34.70767179386624);
        coordenadasSesenta = List.of(
                coordenada7, coordenada8, coordenada9
        );
        sesenta = new Santuario("sesenta", 40, coordenadasSesenta);
        ubicacionService.crear(sesenta);

        coordenadaunq1 = new Coordenada(-58.27901875103403, -34.70749455949888);
        coordenadaunq2 = new Coordenada(-58.277776939807765, -34.7064736979796);
        coordenadaunq3 = new Coordenada(-58.27857310103734, -34.70581507095846);
        coordenadaunq4 = new Coordenada(-58.27983994878058, -34.70687710444034);
        coordenadasUnqui = List.of(
                coordenadaunq1, coordenadaunq2, coordenadaunq3, coordenadaunq4
        );
        unqui = new Santuario("Universidad de Quilmes", 50, coordenadasUnqui);
        ubicacionService.crear(unqui);

        coordenadaplaza1 = new Coordenada(-58.27403768684293, -34.70567282638453);
        coordenadaplaza2 = new Coordenada(-58.2749704191111,-34.70533428168915);
        coordenadaplaza3 = new Coordenada(-58.27567436799353,-34.70619076815329);
        coordenadaplaza4 = new Coordenada(-58.274706438280816, -34.70647143915347);
        coordenadasPlaza = List.of(
                coordenadaplaza1, coordenadaplaza2, coordenadaplaza3, coordenadaplaza4
        );
        plazaDelMaestro = new Santuario("Plaza", 50, coordenadasPlaza);
        ubicacionService.crear(plazaDelMaestro);

        coordenadaVat1 = new Coordenada(12.45, 41.90);
        coordenadaVat2 = new Coordenada(12.46, 41.91);
        coordenadaVat3 = new Coordenada(12.50, 41.89);
        coordenadasVat = List.of(
                coordenadaVat1, coordenadaVat2, coordenadaVat3
        );
        vaticano = new Cementerio("El Vaticano", 50, coordenadasVat);
        ubicacionService.crear(vaticano);

        lolo = new Medium("Lolo", 100, 10, dostrece, coordenada1);
        mediumService.crear(lolo);

        olol = new Medium("Evil Lolo", 100, 2, dostrece, coordenada1);
        mediumService.crear(olol);

        pancho = new Medium("Pancho", 100, 25, desierto, coordenada4);
        mediumService.crear(pancho);

        fabi = new Medium("Fabi", 100, 10, unqui, coordenadaunq1);
        mediumService.crear(fabi);

        boo = new Angelical("Boo", desierto, coordenada4);
        boo.setNivelDeConexion(10);
        espirituService.crear(boo);

        git = new Demoniaco("Git", desierto, coordenada4);
        git.setNivelDeConexion(10);
        espirituService.crear(git);

        yokai = new Demoniaco("Yokai", sesenta, coordenada7);
        espirituService.crear(yokai);

        crowley = new Demoniaco("Crowley", dostrece, coordenada2);
        espirituService.crear(crowley);

        jellicent = new Angelical("Jellicent", dostrece, coordenada3);
        espirituService.crear(jellicent);

        casper = new Angelical("Casper", plazaDelMaestro, coordenadaplaza1);
        espirituService.crear(casper);

        querubin = new Angelical("Querubin", vaticano, coordenadaVat1);
        espirituService.crear(querubin);
    }

    @Test
    void testCrear() {
        Medium fabi = new Medium("Fabi", 100, 10, dostrece, coordenada1);

        Medium fabiPersistido = mediumService.crear(fabi);

        assertEquals("Fabi", fabiPersistido.getNombre());
    }

    @Test
    void crearMediumConCoordenadaFueraDeSuUbicacionFalla() {
        var coordOut = new Coordenada(-40.0, -10.0);

        var tobi = new Medium("Tobi", 500, 499, dostrece, coordOut);

        assertThrows(CoordenadaFueraDeUbicacionException.class, () -> mediumService.crear(tobi));
    }

    @Test
    void testLanzaExcepcionAlPersistirSiManaMaxEsNegativo() {
        Medium fabi = new Medium("fabi", -100, 200, dostrece, coordenada1);

        assertThrows(DataIntegrityViolationException.class, () -> mediumService.crear(fabi));
    }

    @Test
    void testLanzaExcepcionAlPersistirSiManaEsNegativo() {
        Medium fabi = new Medium("fabi", 100, -100, dostrece, coordenada1);

        assertThrows(DataIntegrityViolationException.class, () -> mediumService.crear(fabi));
    }

    @Test
    void testLanzaExcepcionAlPersistirSiManaEsMayorAManaMax() {
        Medium fabi = new Medium("fabi", 100, 200, dostrece, coordenada1);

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

        assertEquals(4, todosLosMediums.size());
        assertEquals("Evil Lolo", todosLosMediums.get(0).getNombre());
        assertEquals("Fabi", todosLosMediums.get(1).getNombre());
        assertEquals("Lolo", todosLosMediums.get(2).getNombre());
        assertEquals("Pancho", todosLosMediums.get(3).getNombre());
    }

    @Test
    void testRecuperarTodosSinMediumsPersistidos() {
        mediumService.eliminar(lolo);
        mediumService.eliminar(olol);
        mediumService.eliminar(pancho);
        mediumService.eliminar(fabi);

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
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta, coordenada7);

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
        Medium fabi = new Medium("Fabi", 100, 100, dostrece, coordenada2);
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
        assertEquals(yokaiActualizado.get().getCoordenada(), loloActualizado.get().getCoordenada());
    }

    @Test
    void testMediumEnSantuarioInvocaAngelCorrectamente() {
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta, coordenada7);
        mediumService.crear(ivar);

        mediumService.invocar(ivar.getId() , boo.getId());

        var ivarActualizado = mediumService.recuperar(ivar.getId());
        var booActualizado = espirituService.recuperar(boo.getId());

        assertEquals(490, ivarActualizado.get().getMana());
        assertEquals(ivar.getUbicacion().getNombre() , booActualizado.get().getUbicacion().getNombre());
        assertEquals(booActualizado.get().getCoordenada(), ivarActualizado.get().getCoordenada());
    }

    @Test
    void testMediumEnSantuarioInvocaADemonioYLanzaExcepcion() {
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta, coordenada8);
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
        assertNotEquals(olol.getCoordenada(), yokaiActualizado.get().getCoordenada());
    }

    @Test
    void testSeLanzaUnaExcepcionSiElEspirituAInvocarNoEstaLibre() {
        mediumService.invocar(lolo.getId() , yokai.getId());
        espirituService.conectar(yokai.getId(), lolo);

        assertThrows(EspirituNoLibreException.class, () ->
                mediumService.invocar(olol.getId(), yokai.getId()));
    }

    @Test
    void testLanzaUnaExceptionSiLaDistanciaAlInvocarSupera50km() {
        assertThrows(EspirituMuyLejanoException.class, () ->
                mediumService.invocar(fabi.getId(), querubin.getId()));
    }

    @Test
    void testInvocacionExitosaConDistanciaMenorA50km() {
        mediumService.invocar(fabi.getId(), casper.getId());

        var fabiActualizado = mediumService.recuperar(fabi.getId());
        var ubicacionFabi = fabiActualizado.get().getUbicacion();
        var casperActualizadoUbi = espirituService.recuperar(casper.getId()).get().getUbicacion();

        assertEquals(0, fabiActualizado.get().getMana());
        assertEquals(ubicacionFabi.getNombre(), casperActualizadoUbi.getNombre());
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
        Medium ivar = new Medium("Ivar", 1000, 500, sesenta, coordenada9);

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