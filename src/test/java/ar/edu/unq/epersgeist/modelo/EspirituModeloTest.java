package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.ConexionInvalidaException;
import ar.edu.unq.epersgeist.modelo.exception.LimiteConexionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}
