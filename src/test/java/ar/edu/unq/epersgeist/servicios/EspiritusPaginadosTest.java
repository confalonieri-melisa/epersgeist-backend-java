package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.PaginacionInvalidaException;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.testService.TestService;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Sort;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(TestServiceConfig.class)
class EspiritusPaginadosTest {

    @Autowired
    private EspirituService espirituService;
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private TestService testService;

    private Espiritu boo;
    private Espiritu git;
    private Espiritu yokai;
    private Espiritu crowley;
    private Espiritu banette;
    private Espiritu duskull;
    private Espiritu phantump;
    private Espiritu dreepy;
    private Espiritu mimikyu;
    private Ubicacion sesenta;

    @BeforeEach
    void prepare() {
        var coordenada1 = new Coordenada(10.0, 20.0);
        var coordenada2 = new Coordenada(30.0, 40.0);
        var coordenada3 = new Coordenada(30.0, -40.0);
        var coordenadasSesenta = List.of(
                coordenada1, coordenada2, coordenada3
        );
        sesenta = new Cementerio("sesenta", 50, coordenadasSesenta);
        ubicacionService.crear(sesenta);

        yokai = new Demoniaco("Yokai", sesenta, coordenada1);
        yokai.setNivelDeConexion(25);
        espirituService.crear(yokai);

        crowley = new Demoniaco("Crowley", sesenta, coordenada1);
        crowley.setNivelDeConexion(23);
        espirituService.crear(crowley);

        duskull = new Demoniaco("Duskull", sesenta, coordenada1);
        duskull.setNivelDeConexion(21);
        espirituService.crear(duskull);

        git = new Demoniaco("Git", sesenta, coordenada1);
        git.setNivelDeConexion(21);
        espirituService.crear(git);

        phantump = new Demoniaco("Phantump", sesenta, coordenada1);
        phantump.setNivelDeConexion(15);
        espirituService.crear(phantump);

        mimikyu = new Demoniaco("Mimikyu", sesenta, coordenada1);
        mimikyu.setNivelDeConexion(13);
        espirituService.crear(mimikyu);

        boo = new Demoniaco("Boo", sesenta, coordenada1);
        boo.setNivelDeConexion(11);
        espirituService.crear(boo);

        banette = new Demoniaco("Banette", sesenta, coordenada1);
        banette.setNivelDeConexion(11);
        espirituService.crear(banette);

        dreepy = new Demoniaco("Dreepy", sesenta, coordenada1);
        dreepy.setNivelDeConexion(0);
        espirituService.crear(dreepy);


//  tablita con el niv de conexion final de los espiritus
//        ___________________
//        |yokai    |   25  |
//        |crowley  |	23  |
//        |git	    |   21  |
//        |duskull  |	21  |
//        |phantum  |	15  |
//        |mimikyu  |	13  |
//        |boo	    |   11  |
//        |banette  |	11  |
//        |dreepy	|   0   |
//        -------------------

    }

    @Test
    void testEspiritusPaginadosPagina1y4xPaginaDeFormaAscendente() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1 , 4);
        List<Espiritu> espiritus = paginaEspiritu.getContent();

        assertEquals(4 , paginaEspiritu.getNumberOfElements());
        assertEquals(dreepy.getId(), espiritus.get(0).getId());
        assertEquals(boo.getId(), espiritus.get(1).getId());
        assertEquals(banette.getId(), espiritus.get(2).getId());
        assertEquals(mimikyu.getId(), espiritus.get(3).getId());
    }

    @Test
    void testEspiritusPaginadosPagina1y4xPaginaDeFormaDescendente() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Sort.Direction.DESC, 1 , 4);
        List<Espiritu> espiritus = paginaEspiritu.getContent();

        assertEquals(4 , paginaEspiritu.getNumberOfElements());
        assertEquals(yokai.getId(), espiritus.get(0).getId());
        assertEquals(crowley.getId(), espiritus.get(1).getId());
        assertEquals(git.getId(), espiritus.get(2).getId());
        assertEquals(duskull.getId(), espiritus.get(3).getId());
    }


    @Test
    void testUltimaPaginaContieneMenosDemoniosCuandoTotalNoEsMultiploExacto() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 3 , 4);
        List<Espiritu> espiritus = paginaEspiritu.getContent();

        assertEquals(1, paginaEspiritu.getNumberOfElements());
        assertEquals(yokai.getId(), espiritus.getFirst().getId());
    }

    @Test
    void testPaginaFueraDeRangoDevuelveListaVacia() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 5 , 4);

        assertTrue(paginaEspiritu.isEmpty());
    }

    @Test
    void testCantPorPaginaMayorAlTotalDevuelveTodosLosDemoniosEnLaPag1() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Sort.Direction.DESC, 1 , 100);

        assertEquals(9, paginaEspiritu.getNumberOfElements());
    }

    @Test
    void testPaginacionConCantPorPaginaNegativaFalla() {
        assertThrows(PaginacionInvalidaException.class, () ->
                espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1 , -1)
        );
    }

    @Test
    void testPaginacionConPaginaNegativaFalla() {
        assertThrows(PaginacionInvalidaException.class, () ->
                espirituService.espiritusDemoniacos(Sort.Direction.ASC, -1 , 4)
        );
    }

    @Test
    void testPaginacionConPaginaCeroFalla() {
        assertThrows(PaginacionInvalidaException.class, () ->
                espirituService.espiritusDemoniacos(Sort.Direction.ASC, 0 , 4)
        );
    }

    @Test
    void testPaginacionConCantPorPaginaCeroFalla() {
        assertThrows(PaginacionInvalidaException.class, () ->
                espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1, 0)
        );
    }

    @Test
    void testDemoniosPaginadosnoNoIncluyeEspiritusAngelicales() {
        var coordenada1 = new Coordenada(10.0, 20.0);
        var coordenada2 = new Coordenada(30.0, 40.0);
        var coordenada3 = new Coordenada(30.0, -40.0);
        var coordenadasSesenta = List.of(
                coordenada1, coordenada2, coordenada3
        );
        Ubicacion sesenta = new Cementerio("60", 70, coordenadasSesenta);
        ubicacionService.crear(sesenta);

        var totalEspiritusPrevio = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1, 100).getNumberOfElements();

        Espiritu angel = new Angelical("Aziraphale", sesenta, coordenada1);
        espirituService.crear(angel);

        var paginaEspiritu = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1, 100);

        assertEquals(totalEspiritusPrevio, paginaEspiritu.getNumberOfElements());
        assertTrue(paginaEspiritu.stream().noneMatch(e -> e.getId().equals(angel.getId())));
    }

    @Test
    void testSinEspiritusDevuelvePaginaVacia() {
        espirituService.recuperarTodos().forEach(espirituService::eliminar);

        var paginaEspiritu = espirituService.espiritusDemoniacos(Sort.Direction.ASC, 1, 4);
        assertTrue(paginaEspiritu.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}