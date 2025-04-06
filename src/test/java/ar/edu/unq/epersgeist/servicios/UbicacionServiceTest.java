package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Demoniaco;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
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

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UbicacionServiceTest {
    private UbicacionServiceImpl ubicacionService;
    private MediumServiceImpl mediumService;
    private EspirituServiceImpl espirituService;

    private Ubicacion sesenta;
    private Ubicacion treintaysieteb;

    private Medium lolo;
    private Demoniaco gengar;

    @BeforeEach
    void prepare() {
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO());
        mediumService = new MediumServiceImpl(new HibernateMediumDAO());
        espirituService = new EspirituServiceImpl(new HibernateEspirituDAO());

        treintaysieteb = new Ubicacion("treintaysieteb");
        ubicacionService.crear(treintaysieteb);
        sesenta = new Ubicacion("sesenta");
        ubicacionService.crear(sesenta);

        lolo = new Medium("Lolo", 100, 10, sesenta);
        mediumService.crear(lolo);

        gengar = new Demoniaco("Gengar", sesenta);
        espirituService.crear(gengar);
    }

    @Test
    void testCrear() {
        Ubicacion dostrece = new Ubicacion("213");

        Ubicacion dostrecePersistida = ubicacionService.crear(dostrece);

        assertEquals("213", dostrecePersistida.getNombre());
    }

    @Test
    void testRecuperar() {
        var sesentaPersistida = ubicacionService.recuperar(sesenta.getId());

        assertEquals(sesenta.getNombre(), sesentaPersistida.getNombre());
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
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();

        var todasLasUbicaciones = ubicacionService.recuperarTodos();

        assertTrue(todasLasUbicaciones.isEmpty());
    }

    @Test
    void testActualizarUbicacion() {
        treintaysieteb.setNombre("37b");
        ubicacionService.actualizar(treintaysieteb);

        var treintaysietebPersistida = ubicacionService.recuperar(treintaysieteb.getId());
        assertEquals("37b", treintaysietebPersistida.getNombre());
    }

    @Test
    void testHayMediumsSinEspiritusEnLaUbicacionDada() {
        Medium olol = new Medium("Evil Lolo", 100, 10, sesenta);
        mediumService.crear(olol);

        espirituService.conectar(gengar.getId(), lolo);

        List<Medium> mediums = ubicacionService.mediumsSinEspiritusEn(sesenta.getId());

        assertEquals(1, mediums.size());
        assertEquals("Evil Lolo", mediums.getFirst().getNombre());
    }

    @Test
    void testNoHayNingunMediumsSinEspiritusEnLaUbicacionDada() {
        Medium olol = new Medium("Evil Lolo", 100, 10, sesenta);
        mediumService.crear(olol);
        Demoniaco banette = new Demoniaco("Banette", sesenta);
        espirituService.crear(banette);

        espirituService.conectar(gengar.getId(), lolo);
        espirituService.conectar(banette.getId(), olol);

        List<Medium> mediums = ubicacionService.mediumsSinEspiritusEn(sesenta.getId());

        assertTrue(mediums.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}
