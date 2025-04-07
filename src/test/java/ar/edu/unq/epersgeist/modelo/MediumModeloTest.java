package ar.edu.unq.epersgeist.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MediumModeloTest {

    @Test
    void testElMediumInicialmenteNoTieneEspiritusConectados() {
        Ubicacion dostrece = new Ubicacion("dostrece");
        Medium lolo = new Medium("Lolo", 100, 10, dostrece);

        assertTrue(lolo.getEspiritus().isEmpty());
    }

    @Test
    void testDescansarMedium() {
        Ubicacion dostrece = new Ubicacion("dostrece");
        Medium lolo = new Medium("Lolo", 100, 10, dostrece);
        lolo.descansar();
        assertEquals(25, lolo.getMana());
    }

    @Test
    void testDescansarMediumConManaMax() {
        Ubicacion dostrece = new Ubicacion("dostrece");
        Medium lolo = new Medium("Lolo", 100, 90, dostrece);
        lolo.descansar();
        assertEquals(100, lolo.getMana());
    }
}
