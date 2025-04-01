package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UbicacionServiceTest {
    private UbicacionServiceImpl service;

    @BeforeEach
    void prepare() {
        service = new UbicacionServiceImpl(new HibernateUbicacionDAO());
    }

    @Test
    void testCrear() {
        Ubicacion dostrece = new Ubicacion("213");

        Ubicacion dostrecePersistida = service.crear(dostrece);

        assertEquals("213", dostrecePersistida.getNombre());

    }

}
