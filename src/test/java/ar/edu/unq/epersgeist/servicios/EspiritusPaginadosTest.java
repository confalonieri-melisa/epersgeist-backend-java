package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.modelo.exception.PaginacionInvalidaException;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateEspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EspiritusPaginadosTest {

    private EspirituService espirituService;
    private UbicacionService ubicacionService;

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
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO(), new HibernateEspirituDAO());
        espirituService = new EspirituServiceImpl(new HibernateEspirituDAO());

        sesenta = new Ubicacion("sesenta");
        ubicacionService.crear(sesenta);

        boo = new Demoniaco("Boo", sesenta);
        boo.setNivelDeConexion(20);
        git = new Demoniaco("Git", sesenta);
        git.setNivelDeConexion(50);
        yokai = new Demoniaco("Yokai", sesenta);
        yokai.setNivelDeConexion(90);
        crowley = new Demoniaco("Crowley", sesenta);
        crowley.setNivelDeConexion(60);
        banette = new Demoniaco("Banette", sesenta);
        banette.setNivelDeConexion(20);
        duskull = new Demoniaco("Duskull", sesenta);
        duskull.setNivelDeConexion(50);
        phantump = new Demoniaco("Phantump", sesenta);
        phantump.setNivelDeConexion(40);
        dreepy = new Demoniaco("Dreepy", sesenta);
        dreepy.setNivelDeConexion(10);
        mimikyu = new Demoniaco("Mimikyu", sesenta);
        mimikyu.setNivelDeConexion(30);

        espirituService.crear(boo);
        espirituService.crear(git);
        espirituService.crear(yokai);
        espirituService.crear(crowley);
        espirituService.crear(banette);
        espirituService.crear(duskull);
        espirituService.crear(phantump);
        espirituService.crear(dreepy);
        espirituService.crear(mimikyu);
    }

    @Test
    void testEspiritusPaginadosPagina1y4xPaginaDeFormaAscendente() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 1 , 4);

        assertEquals(4 , paginaEspiritu.size());
        assertEquals(dreepy.getId(), paginaEspiritu.get(0).getId());
        assertEquals(banette.getId(), paginaEspiritu.get(1).getId());
        assertEquals(boo.getId(), paginaEspiritu.get(2).getId());
        assertEquals(mimikyu.getId(), paginaEspiritu.get(3).getId());
    }

    @Test
    void testEspiritusPaginadosPagina1y4xPaginaDeFormaDescendente() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.DESCENDENTE, 1 , 4);

        assertEquals(4 , paginaEspiritu.size());
        assertEquals(yokai.getId(), paginaEspiritu.get(0).getId());
        assertEquals(crowley.getId(), paginaEspiritu.get(1).getId());
        assertEquals(git.getId(), paginaEspiritu.get(2).getId());
        assertEquals(duskull.getId(), paginaEspiritu.get(3).getId());
    }


    @Test
    void testUltimaPaginaContieneMenosDemoniosCuandoTotalNoEsMultiploExacto() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 3 , 4);

        assertEquals(1, paginaEspiritu.size());
        assertEquals(yokai.getId(), paginaEspiritu.get(0).getId());
    }

    @Test
    void testPaginaFueraDeRangoDevuelveListaVacia() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 5 , 4);

        assertTrue(paginaEspiritu.isEmpty());
    }

    @Test
    void testCantPorPaginaMayorAlTotalDevuelveTodosLosDemoniosEnLaPag1() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.DESCENDENTE, 1 , 100);

        assertEquals(9, paginaEspiritu.size());
    }

    @Test
    void testPaginacionConCantPorPaginaNegativaFalla() {
        assertThrows(PaginacionInvalidaException.class, () ->
                espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 1 , -1)
        );
    }

    @Test
    void testPaginacionConPaginaNegativaFalla() {
        assertThrows(PaginacionInvalidaException.class, () ->
                espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, -1 , 4)
        );
    }

    @Test
    void testPaginacionConPaginaCeroFalla() {
        assertThrows(PaginacionInvalidaException.class, () ->
                espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 0 , 4)
        );
    }


    @Test
    void testPaginacionConCantPorPaginaCeroDevuelveUnaListaVacia() {
        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 1, 0);
        assertTrue(paginaEspiritu.isEmpty());
    }

    @Test
    void testDemoniosPaginadosnoNoIncluyeEspiritusAngelicales() {
        var totalEspiritusPrevio = espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 1, 100).size();

        Espiritu angel = new Angelical("Aziraphale", sesenta);
        espirituService.crear(angel);

        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 1, 100);

        assertEquals(totalEspiritusPrevio, paginaEspiritu.size());
        assertTrue(paginaEspiritu.stream().noneMatch(e -> e.getId().equals(angel.getId())));
    }

    @Test
    void testSinEspiritusDevuelveListaVacia() {
        espirituService.eliminarTodos();

        var paginaEspiritu = espirituService.espiritusDemoniacos(Direccion.ASCENDENTE, 1, 4);
        assertTrue(paginaEspiritu.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        espirituService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}