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
        Ubicacion wilde = new Ubicacion("Wilde");

        Ubicacion wildePersistido = service.crear(wilde);

        assertEquals("Wilde", wildePersistido.getNombre());

    }

}
