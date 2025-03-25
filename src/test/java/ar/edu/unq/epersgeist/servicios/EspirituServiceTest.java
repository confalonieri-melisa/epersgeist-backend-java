package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.jdbc.JDBCEspirituDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EspirituServiceTest {

    //pedir un espiritu que no creamos y boom no se puede creo
    //pedir la lista de espiritus y que venga ordenadita
    //que venga la lista vacia de todos
    //actualizar
    //eliminar
    //conectar

    //ahora etsan los eliminar despues de cada test x que explota sino


    private EspirituDAO dao = new JDBCEspirituDAO();
    private EspirituService service = new EspirituServiceImpl(dao);
    private Espiritu casper;
    private Espiritu boo;

    @BeforeEach
    void crearModelo() {
        casper = new Espiritu("fantasma", 100, "casper");
        boo = new Espiritu("8bits", "boo");
    }

    @Test
    void testCrearEspirituYRecuperarConConexionSeteada() {
        service.crear(casper);

        var casperPersistido = service.recuperar(casper.getId());

        assertEquals(casper.getNombre(), casperPersistido.getNombre());
        assertEquals(casper.getNivelDeConexion(), casperPersistido.getNivelDeConexion());
        assertEquals(casper.getTipo(), casperPersistido.getTipo());

        service.eliminar(casper.getId());
    }

    @Test
    void testCrearEspirituSinConexionYELNivelSeaCeroXDefault() {
        service.crear(boo);

        var booPersistido = service.recuperar(boo.getId());

        assertEquals(boo.getNivelDeConexion(), 0);
        assertEquals(booPersistido.getNivelDeConexion(), 0);

        service.eliminar(boo.getId());
    }

    @AfterEach
    void eliminarModelo() {
        //esta comentado porque al matar despues de cada test, hay fantasmas que no existen
        //por lo que falla y explota ;/ ver si se peude sacar el eliminar o que ahcer

        //service.eliminar(casper.getId());
        //service.eliminar(boo.getId());
    }

}
