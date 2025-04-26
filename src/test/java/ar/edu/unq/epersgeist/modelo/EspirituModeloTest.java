package ar.edu.unq.epersgeist.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EspirituModeloTest {

    @Test
    void testEspirituDescansa() {
        Espiritu boo = new Angelical("boo", new Cementerio("Wilde", 50));
        boo.descansar();
        assertEquals(5, boo.getNivelDeConexion());
    }

    @Test
    void testEspirituConNivelMaximoDescansa() {
        Espiritu myrtle = new Demoniaco("myrtle", new Cementerio("Wilde", 50));
        myrtle.setNivelDeConexion(99);
        myrtle.descansar();
        assertEquals(100, myrtle.getNivelDeConexion());
    }

    @Test
    void testLanzaExcepcionSiNombreEsNull() {
        Ubicacion ubicacion = new Cementerio("Wilde", 50);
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
