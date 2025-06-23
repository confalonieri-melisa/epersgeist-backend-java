package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Cuervo;
import ar.edu.unq.epersgeist.servicios.impl.CuervoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class CuervoServiceTest {
    @Autowired
    private CuervoService service;

    @Test
    void agregarCuervo() {
        Cuervo cuervo = new Cuervo("Raven");
        service.agregarCuervo(cuervo);
    }

    @Test
    void recuperarCuervo() {
        Cuervo cuervo = new Cuervo("Pepita");
        service.agregarCuervo(cuervo);

        Cuervo pepita = service.recuperarCuervo(cuervo.getId());

        assertNotNull(pepita);
        assertEquals("Pepita", pepita.getNombre());
    }

    @Test
    void eliminarCuervo() {
        Cuervo cuervo = new Cuervo("Sassy");
        service.agregarCuervo(cuervo);

        Cuervo sassyRecuperada = service.recuperarCuervo(cuervo.getId());
        assertNotNull(sassyRecuperada);

        service.eliminarCuervo(sassyRecuperada.getId());

        Cuervo sassyEliminada = service.recuperarCuervo(cuervo.getId());
        assertNull(sassyEliminada);
    }
}
