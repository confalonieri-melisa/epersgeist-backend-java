package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MediumModeloTest {

    private Coordenada coordLolo;
    private List<Coordenada> coordenadasWilde;
    private Ubicacion wilde;

    @BeforeEach
    void setUp() {
        coordLolo = new Coordenada(15.0, 25.0);
        coordenadasWilde = List.of(new Coordenada(10.0, 20.0),
                coordLolo,
                new Coordenada(15.0, 20.0));

        wilde = new Cementerio("Wilde", 50, coordenadasWilde);
    }

    @Test
    void testElMediumInicialmenteNoTieneEspiritusConectados() {
        Medium lolo = new Medium("Lolo", 100, 10, wilde, coordLolo);

        assertTrue(lolo.getEspiritus().isEmpty());
    }

    @Test
    void testLanzaExcepcionSiNombreEsNull() {
        assertThrows(NullPointerException.class, () -> {
            new Medium(null, 100, 90, wilde, coordLolo);
        });
    }

    @Test
    void testLanzaExcepcionSiUbicacionEsNull() {
        assertThrows(NullPointerException.class, () -> {
            new Medium("Lolo", 100, 90, null, coordLolo);
        });
    }

    @Test
    void testLanzaExcepcionSiManaMaxEsNull() {
        assertThrows(NullPointerException.class, () -> {
            new Medium("Lolo", null, 90, wilde, coordLolo);
        });
    }

    @Test
    void testLanzaExcepcionSiManaEsNull() {
        assertThrows(NullPointerException.class, () -> {
            new Medium("Lolo", 100, null, wilde, coordLolo);
        });
    }
}