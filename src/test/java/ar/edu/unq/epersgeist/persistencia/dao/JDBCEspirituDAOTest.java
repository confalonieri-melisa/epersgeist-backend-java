package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.persistencia.dao.jdbc.JDBCEspirituDAO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JDBCEspirituDAOTest {
    private EspirituDAO dao = new JDBCEspirituDAO();
    private Espiritu espirituTest;

    @BeforeEach
    void crearModelo(){
        espirituTest = new Espiritu("fantasma", 0, "casper");
    }

    @Test
    void testCrearEspiritu(){
        dao.crear(espirituTest);

        var otroEspiritu = dao.recuperar(espirituTest.getId());

        assertEquals(espirituTest.getNombre(), espirituTest.getNombre());
        assertEquals(espirituTest.getNivelDeConexion(), otroEspiritu.getNivelDeConexion());
        assertEquals(espirituTest.getTipo(), otroEspiritu.getTipo());

        Assertions.assertNotEquals(espirituTest, otroEspiritu);
    }

    @AfterEach
    void eliminarModelo() {
        //dao.eliminar(espirituTest.getId());
    }

}