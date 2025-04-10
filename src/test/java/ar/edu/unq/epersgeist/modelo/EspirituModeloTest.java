package ar.edu.unq.epersgeist.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EspirituModeloTest {

    @Test
    void testEspirituDescansa() {
        Espiritu boo = new Angelical("boo", new Ubicacion("Wilde"));
        boo.descansar();
        assertEquals(5, boo.getNivelDeConexion());
    }

    @Test
    void testEspirituConNivelMaximoDescansa() {
        Espiritu myrtle = new Demoniaco("myrtle", new Ubicacion("Wilde"));
        myrtle.setNivelDeConexion(99);
        myrtle.descansar();
        assertEquals(100, myrtle.getNivelDeConexion());
    }

    @Test
    void testLanzaExcepcionSiNombreEsNull() {
        Ubicacion ubicacion = new Ubicacion("Wilde");
        assertThrows(NullPointerException.class, () -> {
            new Angelical(null, ubicacion);
        });
    }

    @Test
    void testLanzaExcepcionSiUbicacionEsNull() {
        assertThrows(NullPointerException.class, () -> {
            new Angelical("Myrtle", null);
        });
    }

}
