package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.ConexionInvalidaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EspirituModeloTest {

    @Test
    void testEspirituConConexionNegativaFalla() {
        assertThrows(ConexionInvalidaException.class, () ->
                new Angelical("boo", -6, new Ubicacion("Wilde"))
        );
    }

    @Test
    void testEspirituConConexionMayorA100Falla() {
        assertThrows(ConexionInvalidaException.class, () ->
                new Angelical("boo", 600, new Ubicacion("Wilde"))
        );
    }

    @Test
    void testEspirituDescansa() {
        Espiritu boo = new Angelical("boo", 50, new Ubicacion("Wilde"));
        boo.descansar();
        assertEquals(55, boo.getNivelDeConexion());
    }

    @Test
    void testEspirituConNivelMaximoDescansa() {
        Espiritu myrtle = new Demoniaco("myrtle", 99, new Ubicacion("Wilde"));
        myrtle.descansar();
        assertEquals(100, myrtle.getNivelDeConexion());
    }
}
