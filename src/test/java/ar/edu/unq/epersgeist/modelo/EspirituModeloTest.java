package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EspirituModeloTest {

    @Test
    void testEspirituConNivelMaximoDescansa() {
        var coordMyrtle = new Coordenada(15.0, 25.0);
        var coordenadasWilde = List.of(new Coordenada(10.0, 20.0),
                                       coordMyrtle,
                                       new Coordenada(15.0, 20.0));

        Espiritu myrtle = new Demoniaco("myrtle", new Cementerio("Wilde", 50, coordenadasWilde), coordMyrtle);
        myrtle.setNivelDeConexion(99);
        myrtle.descansar();
        assertEquals(100, myrtle.getNivelDeConexion());
    }

    @Test
    void testLanzaExcepcionSiNombreEsNull() {
        var coordUbi = new Coordenada(15.0, 25.0);
        var coordenadasWilde = List.of(new Coordenada(10.0, 20.0),
                coordUbi,
                new Coordenada(15.0, 20.0));
        Ubicacion ubicacion = new Cementerio("Wilde", 50, coordenadasWilde);
        assertThrows(NullPointerException.class, () -> {
            new Angelical(null, ubicacion, coordUbi);
        });
    }

    @Test
    void testLanzaExcepcionSiUbicacionEsNull() {
        var coordMyrtle = new Coordenada(15.0, 25.0);
        assertThrows(NullPointerException.class, () -> {
            new Angelical("Myrtle", null, coordMyrtle);
        });
    }
}