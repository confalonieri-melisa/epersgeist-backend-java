package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.*;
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
public class UbicacionServiceTest {
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private MediumService mediumService;
    @Autowired
    private EspirituService espirituService;
    @Autowired
    private TestService testService;

    private Ubicacion sesenta;
    private Ubicacion treintaysieteb;
    private List<Coordenada> coordenadasSesenta;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;
    private List<Coordenada> coordenadasTreintaysieteb;
    private Coordenada coordenada4;
    private Coordenada coordenada5;
    private Coordenada coordenada6;

    private Medium lolo;
    private Demoniaco gengar;

    @BeforeEach
    void prepare() {
        coordenada1 = new Coordenada(10.0, 20.0);
        coordenada2 = new Coordenada(30.0, 40.0);
        coordenada3 = new Coordenada(30.0, -40.0);
        coordenadasSesenta = List.of(
                coordenada1, coordenada2, coordenada3
        );
        sesenta = new Cementerio("sesenta", 70, coordenadasSesenta);
        ubicacionService.crear(sesenta);

        coordenada4 = new Coordenada(50.0, 60.0);
        coordenada5 = new Coordenada(70.0, 80.0);
        coordenada6 = new Coordenada(70.0, -80.0);
        coordenadasTreintaysieteb = List.of(
                coordenada4, coordenada5, coordenada6
        );
        treintaysieteb = new Cementerio("treintaysieteb", 30, coordenadasTreintaysieteb);
        ubicacionService.crear(treintaysieteb);

        lolo = new Medium("Lolo", 100, 10, sesenta, coordenada2);
        mediumService.crear(lolo);

        gengar = new Demoniaco("Gengar", sesenta, coordenada2);
        espirituService.crear(gengar);
    }

    @Test
    void testCrear() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasDostrece = List.of(
                coordenada7, coordenada8, coordenada9
        );

        Ubicacion dostrece = new Santuario("213", 40, coordenadasDostrece);

        Ubicacion dostrecePersistida = ubicacionService.crear(dostrece);

        assertEquals("213", dostrecePersistida.getNombre());
    }

    @Test
    void testCrearConNombreRepetidoFalla() {
        Ubicacion sesentaDuplicado = new Santuario("sesenta", 50, coordenadasSesenta);

        assertThrows(NombreDeUbicacionRepetidoException.class, () -> ubicacionService.crear(sesentaDuplicado));
    }

    @Test
    void crearUbicacionConCoordenadasInsuficientesFalla() {
        var coordInsuf1 = new Coordenada(1.0, 2.0);
        var coordInsuf2 = new Coordenada(3.0, 4.0);

        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", 30, List.of(coordInsuf1, coordInsuf2));

        assertThrows(CoordenadasInsuficientesException.class, () -> ubicacionService.crear(cincuentaydos));
    }

    @Test
    void testRecuperarUbicacion() {
        var sesentaPersistida = ubicacionService.recuperar(sesenta.getId());

        assertEquals(sesenta.getNombre(), sesentaPersistida.get().getNombre());
    }

    @Test
    void testRecuperarUbicacionInexistente() {
        Long id = (long) -1;
        var ubicacion = ubicacionService.recuperar(id);

        assertTrue(ubicacion.isEmpty());
    }

    @Test
    void testRecuperarTodasLasUbicacionesXOrdenAlfabetico() {
        var todasLasUbicaciones = ubicacionService.recuperarTodos();

        assertEquals(2, todasLasUbicaciones.size());
        assertEquals("sesenta", todasLasUbicaciones.get(0).getNombre());
        assertEquals("treintaysieteb", todasLasUbicaciones.get(1).getNombre());
    }

    @Test
    void testRecuperarTodosSinUbicacionesPersistidas() {
        testService.cleanUp();

        var todasLasUbicaciones = ubicacionService.recuperarTodos();

        assertTrue(todasLasUbicaciones.isEmpty());
    }

    @Test
    void testActualizarUbicacion() {
        treintaysieteb.setNombre("37b");
        ubicacionService.actualizar(treintaysieteb);

        var treintaysietebPersistida = ubicacionService.recuperar(treintaysieteb.getId());
        assertEquals("37b", treintaysietebPersistida.get().getNombre());
    }

    @Test
    void testActualizarUbicacionInexistente() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", 30, coordenadasCincuentaydos);

        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.actualizar(cincuentaydos) );
    }

    @Test
    void testHayMediumsSinEspiritusEnLaUbicacionDada() {
        List<Medium> mediums = ubicacionService.mediumsSinEspiritusEn(sesenta.getId());

        assertEquals(1, mediums.size());
        assertEquals("Lolo", mediums.getFirst().getNombre());
    }

    @Test
    void testNoHayNingunMediumsSinEspiritusEnLaUbicacionDada() {
        espirituService.conectar(gengar.getId(), lolo);

        List<Medium> mediums = ubicacionService.mediumsSinEspiritusEn(sesenta.getId());

        assertTrue(mediums.isEmpty());
    }

    @Test
    void testEliminarUbicacion() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", 30, coordenadasCincuentaydos);
        ubicacionService.crear(cincuentaydos);

        ubicacionService.eliminar(cincuentaydos);

        var aulaEliminada = ubicacionService.recuperar(cincuentaydos.getId());
        assertTrue(aulaEliminada.isEmpty());
    }

    @Test
    void testCrearUbicacionConNombreDeUbicacionBorrada() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", 30, coordenadasCincuentaydos);

        var cincuentaYDosPersistida = ubicacionService.crear(cincuentaydos);
        ubicacionService.eliminar(cincuentaYDosPersistida);

        var cincuentaYDosPersistida2 = ubicacionService.crear(cincuentaydos);

        assertEquals("cincuentaydos", cincuentaYDosPersistida2.getNombre());
    }

    @Test
    void testEliminarUbicacionConEspiritus() {
        assertThrows(EliminarUbicacionException.class, () -> ubicacionService.eliminar(sesenta));
    }

    @Test
    void testEliminarUbicacionConMedium() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", 30, coordenadasCincuentaydos);
        ubicacionService.crear(cincuentaydos);

        Medium pancho = new Medium("Pancho", 100, 25, cincuentaydos, coordenada7);
        mediumService.crear(pancho);

        assertThrows(EliminarUbicacionException.class, () -> ubicacionService.eliminar(cincuentaydos));
    }

    @Test
    void testDeleteUbicacionInexistente() {
        int cantidadInicial = ubicacionService.recuperarTodos().size();
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", 20, coordenadasCincuentaydos);

        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.eliminar(cincuentaydos));

        int cantidadFinal = ubicacionService.recuperarTodos().size();

        assertEquals(cantidadInicial, cantidadFinal);
    }

    @Test
    void testRecuperarEspiritusEnUnaUbicacion() {
        Demoniaco crowley = new Demoniaco("Crowley", sesenta, coordenada2);
        espirituService.crear(crowley);

        List<Espiritu> espiritusEnSesenta = ubicacionService.espiritusEn(sesenta.getId());

        assertEquals(2, espiritusEnSesenta.size());
        assertEquals("Gengar", espiritusEnSesenta.getFirst().getNombre());
        assertEquals("Crowley", espiritusEnSesenta.get(1).getNombre());
    }

    @Test
    void testRecuperarEspiritusEnUnaUbicacionVacia() {
        List<Espiritu> espiritusEn37b = ubicacionService.espiritusEn(treintaysieteb.getId());

        assertTrue(espiritusEn37b.isEmpty());
    }

    @Test
    void testRecuperarEspiritusEnUnaUbicacionInexistente() {
        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.espiritusEn((long) -1));
    }

    @Test
    void testLanzaExcepcionAlPersistirSiFlujoDeEnergiaEsNegativo() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", -20, coordenadasCincuentaydos);

        assertThrows(DataIntegrityViolationException.class, () -> ubicacionService.crear(cincuentaydos));
    }

    @Test
    void testLanzaExcepcionAlPersistirSiFlujoDeEnergiaEsMayorA100() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaydos = new Cementerio("cincuentaydos", 200, coordenadasCincuentaydos);

        assertThrows(DataIntegrityViolationException.class, () -> ubicacionService.crear(cincuentaydos));
    }

    // Tests Neo4J ----------------------------------------------------------------------------------------------------

    @Test
    void testConectarUbicacionesDistintas() {
        ubicacionService.conectar(treintaysieteb.getId(), sesenta.getId());

        assertTrue(ubicacionService.estanConectadas(treintaysieteb.getId(), sesenta.getId()));
    }

    @Test
    void testConectarUbicacionesIguales() {
        assertThrows(MismoIdException.class, () ->
                ubicacionService.conectar(treintaysieteb.getId(), treintaysieteb.getId()));
    }

    @Test
    void testConectarUbicacionOrigenODestinoInexistente() {
        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.conectar((long) -1, treintaysieteb.getId()));

        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.conectar(treintaysieteb.getId(), (long) -1));
    }

    @Test
    void testVerificarQueDosUbicacionesNoEstanConectadas() {
        assertFalse(ubicacionService.estanConectadas(treintaysieteb.getId(), sesenta.getId()));
    }

    @Test
    void testEstanConectadasFallaConUbicacionesInexistentes() {
        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.estanConectadas((long) -1, treintaysieteb.getId()));

        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.estanConectadas(treintaysieteb.getId(), (long) -1));
    }

    @Test
    void testUbicacionesSobrecargadas() {
        var coordenada7 = new Coordenada(1.0, 2.0);
        var coordenada8 = new Coordenada(3.0, 4.0);
        var coordenada9 = new Coordenada(3.0, -4.0);
        var coordenadasCincuentaydos = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion cincuentaYdos = new Cementerio("cincuentaydos", 80, coordenadasCincuentaydos);
        ubicacionService.crear(cincuentaYdos);

        var ubicacionesSobrecargadas = ubicacionService.ubicacionesSobrecargadas(40);
        assertEquals(2, ubicacionesSobrecargadas.size());
    }

    @Test
    void testNoHayUbicacionesSobrecargadas() {
        var ubicacionesSobrecargadas = ubicacionService.ubicacionesSobrecargadas(80);
        assertTrue(ubicacionesSobrecargadas.isEmpty());
    }

    @Test
    void testFallaPedirLasUbicacionesConUmbralNegativo() {
       assertThrows(UmbralDeEnergiaNoPermitidoException.class, () -> ubicacionService.ubicacionesSobrecargadas(-1));
    }
    @Test
    void testFallaPedirLasUbicacionesConUmbralMayorA100() {
        assertThrows(UmbralDeEnergiaNoPermitidoException.class, () -> ubicacionService.ubicacionesSobrecargadas(110));
    }

    @Test
    void testCaminoMasCortoEntreDosUbicacionesConectadasAUnSaltoDeDistancia() {
        ubicacionService.conectar(treintaysieteb.getId(), sesenta.getId());

        List<Ubicacion> camino = ubicacionService.caminoMasCorto(treintaysieteb.getId(), sesenta.getId());
        assertEquals(2, camino.size());
        assertEquals(treintaysieteb.getId(), camino.get(0).getId());
        assertEquals(sesenta.getId(), camino.get(1).getId());
    }

    @Test
    void testCaminoMasCortoEntreDosUbicacionesConectadasIndirectamente() {
        var coordenada1 = new Coordenada(10.0, 20.0);
        var coordenada2 = new Coordenada(30.0, 40.0);
        var coordenada3 = new Coordenada(30.0, -40.0);
        var coordenadasDostrece = List.of(
                coordenada1, coordenada2, coordenada3
        );

        Ubicacion dostrece = new Santuario("213", 40, coordenadasDostrece);
        ubicacionService.crear(dostrece);

        ubicacionService.conectar(treintaysieteb.getId(), sesenta.getId());
        ubicacionService.conectar(sesenta.getId(), dostrece.getId());

        List<Ubicacion> camino = ubicacionService.caminoMasCorto(treintaysieteb.getId(), dostrece.getId());
        assertEquals(3, camino.size());
        assertEquals(treintaysieteb.getId(), camino.get(0).getId());
        assertEquals(sesenta.getId(), camino.get(1).getId());
        assertEquals(dostrece.getId(), camino.get(2).getId());
    }

    @Test
    void testNoSePuedeEncontrarElCaminoMasCortoEntreUbicacionesNoConectadas() {
        assertThrows(UbicacionesNoConectadasException.class, () ->
                ubicacionService.caminoMasCorto(treintaysieteb.getId(), sesenta.getId()));
    }

    @Test
    void testCaminoMasCortoConUbicacionInexistente() {
        Long idInvalido = (long) -1;
        assertThrows(UbicacionNoEncontradaException.class, () ->
                ubicacionService.caminoMasCorto(treintaysieteb.getId(), idInvalido));
    }

    @Test
    void testCaminoMasCortoSeleccionaElDeMenorCantidadDeSaltos() {
        var coordenada1 = new Coordenada(1.0, 2.0);
        var coordenada2 = new Coordenada(3.0, 4.0);
        var coordenada3 = new Coordenada(3.0, -4.0);
        var coordenadasTaira = List.of(
                coordenada1, coordenada2, coordenada3
        );
        Ubicacion taira = new Santuario("taira", 10, coordenadasTaira);
        ubicacionService.crear(taira);

        var coordenada4 = new Coordenada(5.0, 6.0);
        var coordenada5 = new Coordenada(7.0, 8.0);
        var coordenada6 = new Coordenada(9.0, -8.0);
        var coordenadasDostrece = List.of(
                coordenada4, coordenada5, coordenada6
        );
        Ubicacion dostrece = new Santuario("dostrece", 10, coordenadasDostrece);
        ubicacionService.crear(dostrece);

        var coordenada7 = new Coordenada(10.0, 20.0);
        var coordenada8 = new Coordenada(30.0, 40.0);
        var coordenada9 = new Coordenada(30.0, -40.0);
        var coordenadasRosa = List.of(
                coordenada7, coordenada8, coordenada9
        );
        Ubicacion rosa = new Santuario("rosa", 10, coordenadasRosa);
        ubicacionService.crear(rosa);

        // Camino corto: 37B -> 60
        ubicacionService.conectar(treintaysieteb.getId(), sesenta.getId());

        // Camino largo: 37B -> Taira -> 213 -> Rosa -> 60
        ubicacionService.conectar(treintaysieteb.getId(), dostrece.getId());
        ubicacionService.conectar(dostrece.getId(), taira.getId());
        ubicacionService.conectar(taira.getId(), rosa.getId());
        ubicacionService.conectar(rosa.getId(), sesenta.getId());

        List<Ubicacion> camino = ubicacionService.caminoMasCorto(treintaysieteb.getId(), sesenta.getId());

        assertEquals(2, camino.size());
        assertEquals(treintaysieteb.getId(), camino.get(0).getId());
        assertEquals(sesenta.getId(), camino.get(1).getId());
    }

    @Test
    void testCaminoMasCortoHaciaLaMismaUbicacionConCiclosEnElGrafo() {
        var coordenada4 = new Coordenada(5.0, 6.0);
        var coordenada5 = new Coordenada(7.0, 8.0);
        var coordenada6 = new Coordenada(9.0, -8.0);
        var coordenadasDostrece = List.of(
                coordenada4, coordenada5, coordenada6
        );
        Ubicacion dostrece = new Santuario("dostrece", 10, coordenadasDostrece);
        ubicacionService.crear(dostrece);

        ubicacionService.conectar(treintaysieteb.getId(), sesenta.getId());
        ubicacionService.conectar(sesenta.getId(), dostrece.getId());
        ubicacionService.conectar(dostrece.getId(), treintaysieteb.getId());

        List<Ubicacion> camino = ubicacionService.caminoMasCorto(treintaysieteb.getId(), treintaysieteb.getId());

        assertEquals(4, camino.size());
        assertEquals(treintaysieteb.getId(), camino.get(0).getId());
        assertEquals(sesenta.getId(), camino.get(1).getId());
        assertEquals(dostrece.getId(), camino.get(2).getId());
        assertEquals(treintaysieteb.getId(), camino.get(3).getId());
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}