package ar.edu.unq.epersgeist.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MediumModeloTest {

    @Test
    void testElMediumInicialmenteNoTieneEspiritusConectados() {
        Medium lolo = new Medium("Lolo", 100, 10);

        assertTrue(lolo.getEspiritusAngelicales().isEmpty());
        assertTrue(lolo.getEspiritusDemoniacos().isEmpty());
    }
}
