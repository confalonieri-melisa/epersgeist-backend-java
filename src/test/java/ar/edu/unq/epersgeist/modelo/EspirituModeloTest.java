package ar.edu.unq.epersgeist.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EspirituModeloTest {

    @Test
    void testEspirituConConexionNegativaFalla() {
        //var exceptionConexionInvalida = assertThrows( RuntimeException.class, () -> new Espiritu("fantasma", -6 ,"casper"));
        //var mensajeError = "El nivel de conexion seleccionado es invalido" ;
        //assertTrue(exceptionConexionInvalida.getMessage().contains(mensajeError));
    }

    @Test
    void testEspirituConConexionMayorA100Falla() {
        //var exceptionConexionInvalida = assertThrows( RuntimeException.class, () -> new Espiritu("8bits", 600 ,"boo"));
        //var mensajeError = "El nivel de conexion seleccionado es invalido" ;
        //assertTrue(exceptionConexionInvalida.getMessage().contains(mensajeError));
    }
}
