package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MediumServiceTest {
    private MediumServiceImpl service;

    @BeforeEach
    void prepare() {
        service = new MediumServiceImpl(new HibernateMediumDAO());
    }

    @Test
    void testCrear() {
        Medium lolo = new Medium("Lolo", 100, 10);

        Medium loloPersistido = service.crear(lolo);

        assertEquals("Lolo", loloPersistido.getNombre());

        service.eliminar(loloPersistido);
    }
}
