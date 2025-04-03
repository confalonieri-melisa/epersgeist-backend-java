package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UbicacionServiceTest {
    private UbicacionServiceImpl service;
    private Ubicacion sesenta;
    private Ubicacion treintaysieteb;

    @BeforeEach
    void prepare() {
        service = new UbicacionServiceImpl(new HibernateUbicacionDAO());
        treintaysieteb = new Ubicacion("treintaysieteb");
        service.crear(treintaysieteb);
        sesenta = new Ubicacion("sesenta");
        service.crear(sesenta);
    }

    @Test
    void testCrear() {
        Ubicacion dostrece = new Ubicacion("213");

        Ubicacion dostrecePersistida = service.crear(dostrece);

        assertEquals("213", dostrecePersistida.getNombre());

    }

    @Test
    void testRecuperar() {
        var sesentaPersistida = service.recuperar(sesenta.getId());

        assertEquals(sesenta.getNombre(), sesentaPersistida.getNombre());

    }

    @Test
    void testRecuperarTodasLasUbicacionesXOrdenAlfabetico() {
        var todasLasUbicaciones = service.recuperarTodos();

        assertEquals(2, todasLasUbicaciones.size());
        assertEquals("sesenta", todasLasUbicaciones.get(0).getNombre());
        assertEquals("treintaysieteb", todasLasUbicaciones.get(1).getNombre());
    }

    @Test
    void testRecuperarTodosSinUbicacionesPersistidas() {
        service.eliminar(sesenta);
        service.eliminar(treintaysieteb);

        var todasLasUbicaciones = service.recuperarTodos();

        assertTrue(todasLasUbicaciones.isEmpty());
    }

    //@Test
    //void testActualizarUbicacion() {
    //    treintaysieteb.setNombre("37b");
    //    service.actualizar(treintaysieteb);

    //    var treintaysietebPersistida = service.recuperar(treintaysieteb.getId());
    //    assertEquals("37b", ubicacionActualizada.getNombre());
    //}

    //@Test
    //void testActualizarUbicacionInexistente() {
    //    var ubicacionInexistente = new Ubicación("of77");
    //    ubicacionInexistente.setId(9999);

    //    assertThrows(InexistenteException.class, () -> ubicacionService.actualizar(ubicacionInexistente));
    //}

    @AfterEach
    void cleanUp() {

        service.eliminarTodos();
    }
}
