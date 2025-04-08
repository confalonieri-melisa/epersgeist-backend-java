package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Demoniaco;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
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
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO(), new HibernateEspirituDAO());
        mediumService = new MediumServiceImpl(new HibernateMediumDAO(), new HibernateEspirituDAO());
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
    void testRecuperarUbicacion() {
        var sesentaPersistida = ubicacionService.recuperar(sesenta.getId());

        assertEquals(sesenta.getNombre(), sesentaPersistida.getNombre());
    }

    @Test
    void testRecuperarUbicacionInexistente() {
        Long id = (long) -1;
        var ubicacion = ubicacionService.recuperar(id);

        assertNull(ubicacion);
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
    void testEliminarUbicacionConEspiritusYMediums() {
        assertThrows(ConstraintViolationException.class, () -> ubicacionService.eliminar(sesenta));
    }

    @Test
    void testRecuperarEspiritusEnUnaUbicacion() {
        Demoniaco crowley = new Demoniaco("Crowley", sesenta);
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
        Long id = (long) -1;
        List<Espiritu> espiritus = ubicacionService.espiritusEn(id);

        assertTrue(espiritus.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}
