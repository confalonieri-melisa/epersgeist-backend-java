package ar.edu.unq.epersgeist.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MediumModeloTest {

    @Test
    void testElMediumInicialmenteNoTieneEspiritusConectados() {
        Ubicacion dostrece = new Cementerio("dostrece", 50);
        Medium lolo = new Medium("Lolo", 100, 10, dostrece);

        assertTrue(lolo.getEspiritus().isEmpty());
    }

    @Test
    void testDescansarMedium() {
        Ubicacion dostrece = new Cementerio("dostrece", 50);
        Medium lolo = new Medium("Lolo", 100, 10, dostrece);
        lolo.descansar();
        assertEquals(25, lolo.getMana());
    }

    @Test
    void testDescansarMediumConManaMax() {
        Ubicacion dostrece = new Cementerio("dostrece", 50);
        Medium lolo = new Medium("Lolo", 100, 90, dostrece);
        lolo.descansar();
        assertEquals(100, lolo.getMana());
    }

    @Test
    void testLanzaExcepcionSiNombreEsNull() {
        Ubicacion ubicacion = new Cementerio("Wilde", 60);
        assertThrows(NullPointerException.class, () -> {
            new Medium(null, 100, 90, ubicacion);
        });
    }

    @Test
    void testLanzaExcepcionSiUbicacionEsNull() {
        assertThrows(NullPointerException.class, () -> {
            new Medium("Lolo", 100, 90, null);
        });
    }

    @Test
    void testLanzaExcepcionSiManaMaxEsNull() {
        Ubicacion ubicacion = new Cementerio("Wilde", 60);
        assertThrows(NullPointerException.class, () -> {
            new Medium("Lolo", null, 90, ubicacion);
        });
    }

    @Test
    void testLanzaExcepcionSiManaEsNull() {
        Ubicacion ubicacion = new Cementerio("Wilde", 60);
        assertThrows(NullPointerException.class, () -> {
            new Medium("Lolo", 100, null, ubicacion);
        });
    }


}
