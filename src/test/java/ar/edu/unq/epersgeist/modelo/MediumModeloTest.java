package ar.edu.unq.epersgeist.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MediumModeloTest {

    @Test
    void testElMediumInicialmenteNoTieneEspiritusConectados() {
        Ubicacion dostrece = new Ubicacion("dostrece");
        Medium lolo = new Medium("Lolo", 100, 10, dostrece);

        assertTrue(lolo.getEspiritusAngelicales().isEmpty());
        assertTrue(lolo.getEspiritusDemoniacos().isEmpty());
    }
}
