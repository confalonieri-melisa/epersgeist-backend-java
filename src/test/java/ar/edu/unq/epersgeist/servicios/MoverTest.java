package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.UbicacionLejanaException;
import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.testService.TestService;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(TestServiceConfig.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MoverTest {
    @Autowired
    private MediumService mediumService;

    @Autowired
    private TestService testService;

    private Ubicacion cementerioEzpeleta;
    private List<Coordenada> coordenadasCementerioEzpeleta;
    private Coordenada coordenada1;
    private Coordenada coordenada2;
    private Coordenada coordenada3;

    private Ubicacion iglesia;
    private List<Coordenada> coordenadasIglesia;
    private Coordenada coordenada4;
    private Coordenada coordenada5;
    private Coordenada coordenada6;

    private Ubicacion cementerioChacarita;
    private List<Coordenada> coordenadasCementerioChacarita;
    private Coordenada coordenada7;
    private Coordenada coordenada8;
    private Coordenada coordenada9;

    private Medium lolo;
    private Medium olol;

    private Espiritu myrtle;
    private Espiritu boo;
    private Espiritu git;
    private Espiritu casper;
    private Espiritu chupacabras;

    @Autowired
    private UbicacionService ubicacionService;

    @Autowired
    private EspirituService espirituService;

    @BeforeEach
    void prepare(){
        coordenada1 = new Coordenada(10.0, 20.0);
        coordenada2 = new Coordenada(30.0, 40.0);
        coordenada3 = new Coordenada(30.0, -40.0);
        coordenadasCementerioEzpeleta = List.of(
                coordenada1, coordenada2, coordenada3
        );
        cementerioEzpeleta = new Cementerio("cementerio ezpeleta", 50, coordenadasCementerioEzpeleta);
        ubicacionService.crear(cementerioEzpeleta);

        coordenada4 = new Coordenada(50.0, 60.0);
        coordenada5 = new Coordenada(70.0, 80.0);
        coordenada6 = new Coordenada(70.0, -80.0);
        coordenadasIglesia = List.of(
                coordenada4, coordenada5, coordenada6
        );
        iglesia = new Santuario("iglesia", 50, coordenadasIglesia);
        ubicacionService.crear(iglesia);

        coordenada7 = new Coordenada(90.0, 100.0);
        coordenada8 = new Coordenada(110.0, 120.0);
        coordenada9 = new Coordenada(130.0, -120.0);
        coordenadasCementerioChacarita = List.of(
                coordenada4, coordenada5, coordenada6
        );
        cementerioChacarita = new Cementerio("cementerio chacarita", 50, coordenadasCementerioChacarita);
        ubicacionService.crear(cementerioChacarita);

        ubicacionService.conectar(iglesia.getId(), cementerioEzpeleta.getId());
        ubicacionService.conectar(iglesia.getId(), cementerioChacarita.getId());
        ubicacionService.conectar(cementerioEzpeleta.getId(), cementerioChacarita.getId());
        ubicacionService.conectar(cementerioEzpeleta.getId(), iglesia.getId());
        ubicacionService.conectar(cementerioChacarita.getId(), cementerioEzpeleta.getId());
        ubicacionService.conectar(cementerioChacarita.getId(), iglesia.getId());

        lolo = new Medium("lolo", 100, 50, cementerioEzpeleta, coordenada1);
        mediumService.crear(lolo);

        olol = new Medium("olol", 100, 0, cementerioEzpeleta, coordenada1);
        mediumService.crear(olol);

        myrtle = new Demoniaco("myrtle", cementerioEzpeleta, coordenada1);
        myrtle.setNivelDeConexion(20);
        espirituService.crear(myrtle);
        boo = new Angelical("boo", cementerioEzpeleta, coordenada1);
        boo.setNivelDeConexion(30);
        espirituService.crear(boo);
        git = new Demoniaco("git", cementerioEzpeleta, coordenada1);
        git.setNivelDeConexion(5);
        espirituService.crear(git);
        casper = new Angelical("casper", cementerioEzpeleta, coordenada1);
        casper.setNivelDeConexion(0);
        espirituService.crear(casper);
        chupacabras = new Demoniaco("chupacabras", cementerioEzpeleta, coordenada1);
        chupacabras.setNivelDeConexion(0);
        espirituService.crear(chupacabras);

        espirituService.conectar(myrtle.getId(), lolo);
        espirituService.conectar(boo.getId(), lolo);
        espirituService.conectar(git.getId(), lolo);
    }

    @Test
    void testMoverMediumASantuarioYTodosSusEspiritusSeMuevenConPerdidaPorUbicacion() {
        mediumService.mover(lolo.getId(), iglesia.getId());

        var loloActualizado = mediumService.recuperar(lolo.getId()).get();
        var myrtleActualizada = espirituService.recuperar(myrtle.getId()).get();
        var booActualizado = espirituService.recuperar(boo.getId()).get();
        var gitActualizado = espirituService.recuperar(git.getId()).get();

        assertEquals(loloActualizado.getUbicacion().getId(), iglesia.getId());
        assertEquals(myrtleActualizada.getUbicacion().getId(), iglesia.getId());
        assertEquals(booActualizado.getUbicacion().getId(), iglesia.getId());
        assertEquals(gitActualizado.getUbicacion().getId(), iglesia.getId());

        assertEquals(myrtleActualizada.getNivelDeConexion(), 20);
        assertEquals(booActualizado.getNivelDeConexion(), 40);
        assertEquals(gitActualizado.getNivelDeConexion(), 5);
    }

    @Test
    void testMoverMediumACementerioYTodosSusEspiritusSeMuevenConPerdidaPorUbicacion() {
        mediumService.mover(lolo.getId(), cementerioChacarita.getId());

        var loloActualizado = mediumService.recuperar(lolo.getId()).get();
        var myrtleActualizada = espirituService.recuperar(myrtle.getId()).get();
        var booActualizado = espirituService.recuperar(boo.getId()).get();
        var gitActualizado = espirituService.recuperar(git.getId()).get();

        assertEquals(loloActualizado.getUbicacion().getId(), cementerioChacarita.getId());
        assertEquals(myrtleActualizada.getUbicacion().getId(), cementerioChacarita.getId());
        assertEquals(booActualizado.getUbicacion().getId(), cementerioChacarita.getId());
        assertEquals(gitActualizado.getUbicacion().getId(), cementerioChacarita.getId());

        assertEquals(myrtleActualizada.getNivelDeConexion(), 30);
        assertEquals(booActualizado.getNivelDeConexion(), 35);
        assertEquals(gitActualizado.getNivelDeConexion(), 15);
    }

    @Test
    void testMoverMediumASantuarioYPierdeDemoniaco(){
        espirituService.conectar(chupacabras.getId(), olol);

        mediumService.mover(olol.getId(), iglesia.getId());

        var ololActualizado = mediumService.recuperar(olol.getId()).get();
        var chupacabrasActualizado = espirituService.recuperar(chupacabras.getId()).get();

        assertEquals(ololActualizado.getUbicacion().getId(), iglesia.getId());

        assertEquals(chupacabrasActualizado.getNivelDeConexion(), 0);
        assertNull(chupacabrasActualizado.getMedium());
    }

    @Test
    void testMoverMediumACementerioYPierdeAngelical(){
        espirituService.conectar(casper.getId(), olol);

        mediumService.mover(olol.getId(), cementerioChacarita.getId());

        var ololActualizado = mediumService.recuperar(olol.getId()).get();
        var casperActualizado = espirituService.recuperar(casper.getId()).get();

        assertEquals(ololActualizado.getUbicacion().getId(), cementerioChacarita.getId());

        assertEquals(casperActualizado.getNivelDeConexion(), 0);
        assertNull(casperActualizado.getMedium());
    }

    @Test
    void testMoverMediumAUbicacionNoConectada(){
        var coordenada10 = new Coordenada(50.0, 60.0);
        var coordenada11 = new Coordenada(70.0, 80.0);
        var coordenada12 = new Coordenada(70.0, 50.0);
        var coordenadasNuevaYork = List.of(
                coordenada10, coordenada11, coordenada12
        );
        Ubicacion nuevaYork = new Cementerio("nueva york", 50, coordenadasNuevaYork);
        ubicacionService.crear(nuevaYork);

        assertThrows(UbicacionLejanaException.class, () -> {
            mediumService.mover(lolo.getId(), nuevaYork.getId());
        });
    }

    @AfterEach
    void cleanUp(){
        testService.cleanUp();
    }

}