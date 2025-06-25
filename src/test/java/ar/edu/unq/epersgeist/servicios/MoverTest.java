package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.*;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Santuario;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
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
    private Coordenada coordenada4;
    private Coordenada coordenada5;

    private Ubicacion unqui;
    private List<Coordenada> coordenadasUnqui;
    private Coordenada coordenada6;
    private Coordenada coordenada7;
    private Coordenada coordenada8;
    private Coordenada coordenada9;

    private Ubicacion cementerioChacarita;
    private List<Coordenada> coordenadasCementerioChacarita;

    private Coordenada coordenada10;
    private Coordenada coordenada11;
    private Coordenada coordenada12;

    private Ubicacion plazaDelMaestro;
    private List<Coordenada> coordenadasPlaza;
    private Coordenada coordenadaplaza1;
    private Coordenada coordenadaplaza2;
    private Coordenada coordenadaplaza3;
    private Coordenada coordenadaplaza4;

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
        coordenada1 = new Coordenada(-58.229202672921275,-34.74404789315855);
        coordenada2 = new Coordenada(-58.22315151882113,-34.74063585568581);
        coordenada3 = new Coordenada(-58.222542899638974,-34.743238328246186);
        coordenada4 = new Coordenada(-58.223167841327836,-34.745213257047844);
        coordenada5 = new Coordenada(-58.226271354088524,-34.74647349083663);

        coordenadasCementerioEzpeleta = List.of(coordenada1, coordenada2, coordenada3, coordenada4, coordenada5);
        cementerioEzpeleta = new Cementerio("cementerio ezpeleta", 50, coordenadasCementerioEzpeleta);
        ubicacionService.crear(cementerioEzpeleta);

        coordenada6 = new Coordenada(-58.277898373463444,
                -34.70477046412623);
        coordenada7 = new Coordenada(-58.27971004866423,
                -34.70650040901105);
        coordenada8 = new Coordenada( -58.27809347694658,
                -34.70743983412285);
        coordenada9 = new Coordenada(-58.27671381660099,
                -34.705744278611064);

        // 6km del cementerio de ezpeleta
        coordenadasUnqui = List.of(coordenada6, coordenada7, coordenada8, coordenada9);
        unqui = new Santuario("unqui", 50, coordenadasUnqui);
        ubicacionService.crear(unqui);

        coordenada10 = new Coordenada(-58.45964279231174,
                -34.597204414214794); // 27km de la coordenada3
        coordenada11 = new Coordenada(-58.451731085931485,
                -34.589648086335465);
        coordenada12 = new Coordenada(-58.64455012213267,
                -34.42054575014624);// punta lejana a mas de 30km de la coordenada3

        coordenadasCementerioChacarita = List.of(coordenada10, coordenada11, coordenada12);
        cementerioChacarita = new Cementerio("cementerio chacarita", 50, coordenadasCementerioChacarita);
        ubicacionService.crear(cementerioChacarita);

        coordenadaplaza1 = new Coordenada(-58.27403768684293, -34.70567282638453);
        coordenadaplaza2 = new Coordenada(-58.2749704191111,-34.70533428168915);
        coordenadaplaza3 = new Coordenada(-58.27567436799353,-34.70619076815329);
        coordenadaplaza4 = new Coordenada(-58.274706438280816, -34.70647143915347);
        coordenadasPlaza = List.of(
                coordenadaplaza1, coordenadaplaza2, coordenadaplaza3, coordenadaplaza4
        );
        //No conectada al cementerio de ezpeleta pero a menos de 30km
        plazaDelMaestro = new Santuario("Plaza", 50, coordenadasPlaza);
        ubicacionService.crear(plazaDelMaestro);

        conectarUbicaciones();

        lolo = new Medium("lolo", 100, 50, cementerioEzpeleta, coordenada3);
        mediumService.crear(lolo);

        olol = new Medium("olol", 100, 0, cementerioEzpeleta, coordenada3);
        mediumService.crear(olol);

        crearYConectarEspiritus();
    }

    private void conectarUbicaciones() {
        ubicacionService.conectar(unqui.getId(), cementerioEzpeleta.getId());
        ubicacionService.conectar(unqui.getId(), cementerioChacarita.getId());
        ubicacionService.conectar(cementerioEzpeleta.getId(), cementerioChacarita.getId());
        ubicacionService.conectar(cementerioEzpeleta.getId(), unqui.getId());
        ubicacionService.conectar(cementerioChacarita.getId(), cementerioEzpeleta.getId());
        ubicacionService.conectar(cementerioChacarita.getId(), unqui.getId());
    }

    private void crearYConectarEspiritus() {
        myrtle = new Demoniaco("myrtle", cementerioEzpeleta, coordenada3);
        myrtle.setNivelDeConexion(20);
        espirituService.crear(myrtle);

        boo = new Angelical("boo", cementerioEzpeleta, coordenada3);
        boo.setNivelDeConexion(30);
        espirituService.crear(boo);

        git = new Demoniaco("git", cementerioEzpeleta, coordenada3);
        git.setNivelDeConexion(5);
        espirituService.crear(git);

        casper = new Angelical("casper", cementerioEzpeleta, coordenada3);
        casper.setNivelDeConexion(0);
        espirituService.crear(casper);

        chupacabras = new Demoniaco("chupacabras", cementerioEzpeleta, coordenada3);
        chupacabras.setNivelDeConexion(0);
        espirituService.crear(chupacabras);

        espirituService.conectar(myrtle.getId(), lolo);
        espirituService.conectar(boo.getId(), lolo);
        espirituService.conectar(git.getId(), lolo);
    }

    @Test
    void testMoverMediumASantuarioADistanciaValidaYTodosSusEspiritusSeMuevenConPerdidaPorUbicacion() {
        // coordenada6 está a aproximadamente a 6km de lolo
        mediumService.mover(lolo.getId(), coordenada6.latitud(), coordenada6.longitud());

        var loloActualizado = mediumService.recuperar(lolo.getId()).get();
        var myrtleActualizada = espirituService.recuperar(myrtle.getId()).get();
        var booActualizado = espirituService.recuperar(boo.getId()).get();
        var gitActualizado = espirituService.recuperar(git.getId()).get();

        assertEquals(loloActualizado.getCoordenada(), coordenada6);
        assertEquals(loloActualizado.getUbicacion().getId(), unqui.getId());

        assertEquals(myrtleActualizada.getUbicacion().getId(), unqui.getId());

        assertEquals(myrtleActualizada.getCoordenada(), coordenada6);
        assertEquals(gitActualizado.getCoordenada(), coordenada6);
        assertEquals(booActualizado.getCoordenada(), coordenada6);
        assertEquals(booActualizado.getUbicacion().getId(), unqui.getId());
        assertEquals(gitActualizado.getUbicacion().getId(), unqui.getId());


        assertEquals(20, myrtleActualizada.getNivelDeConexion());
        assertEquals(40, booActualizado.getNivelDeConexion());
        assertEquals(5, gitActualizado.getNivelDeConexion());
    }

    @Test
    void testMoverMediumACementerioYTodosSusEspiritusSeMuevenConPerdidaPorUbicacion() {
        // coordenada10 está a aproximadamente a 27km
        mediumService.mover(lolo.getId(), coordenada10.latitud(), coordenada10.longitud());

        var loloActualizado = mediumService.recuperar(lolo.getId()).get();
        var myrtleActualizada = espirituService.recuperar(myrtle.getId()).get();
        var booActualizado = espirituService.recuperar(boo.getId()).get();
        var gitActualizado = espirituService.recuperar(git.getId()).get();

        assertEquals(loloActualizado.getCoordenada(), coordenada10);
        assertEquals(loloActualizado.getUbicacion().getId(), cementerioChacarita.getId());
        assertEquals(myrtleActualizada.getUbicacion().getId(), cementerioChacarita.getId());
        assertEquals(booActualizado.getUbicacion().getId(), cementerioChacarita.getId());
        assertEquals(gitActualizado.getUbicacion().getId(), cementerioChacarita.getId());

        assertEquals(30, myrtleActualizada.getNivelDeConexion());
        assertEquals(35, booActualizado.getNivelDeConexion());
        assertEquals(15, gitActualizado.getNivelDeConexion());
    }

    @Test
    void testMoverMediumConDistanciaMayorA30KmFallaConUbicacionConectada() {
        // Intentar mover a coordenada12 que está a más de 30km
        assertThrows(UbicacionLejanaException.class, () -> {
            mediumService.mover(lolo.getId(), coordenada12.latitud(), coordenada12.longitud());
        });

        var loloSinCambios = mediumService.recuperar(lolo.getId()).get();
        assertEquals(cementerioEzpeleta.getId(), loloSinCambios.getUbicacion().getId());
    }

    @Test
    void testMoverMediumAUbicacionNoConectadaPeroDistanciaValidaFalla() {
        assertThrows(UbicacionLejanaException.class, () -> {
            mediumService.mover(lolo.getId(), coordenadaplaza1.latitud(), coordenadaplaza1.longitud());
        });

        var loloSinCambios = mediumService.recuperar(lolo.getId()).get();
        assertEquals(cementerioEzpeleta.getId(), loloSinCambios.getUbicacion().getId());
    }

    @Test
    void testMoverMediumASantuarioYPierdeDemoniaco(){
        espirituService.conectar(chupacabras.getId(), olol);

        mediumService.mover(olol.getId(), coordenada8.latitud(), coordenada8.longitud());

        var ololActualizado = mediumService.recuperar(olol.getId()).get();
        var chupacabrasActualizado = espirituService.recuperar(chupacabras.getId()).get();

        assertEquals(ololActualizado.getUbicacion().getId(), unqui.getId());

        assertEquals(0, chupacabrasActualizado.getNivelDeConexion());
        assertNull(chupacabrasActualizado.getMedium());
    }

    @Test
    void testMoverMediumACementerioYPierdeAngelical(){
        espirituService.conectar(casper.getId(), olol);

        mediumService.mover(olol.getId(), coordenada10.latitud(), coordenada10.longitud());

        var ololActualizado = mediumService.recuperar(olol.getId()).get();
        var casperActualizado = espirituService.recuperar(casper.getId()).get();

        assertEquals(ololActualizado.getUbicacion().getId(), cementerioChacarita.getId());

        assertEquals(0, casperActualizado.getNivelDeConexion());
        assertNull(casperActualizado.getMedium());
    }

    @Test
    void testMoverMediumAUbicacionInexistenteFalla() {
        Coordenada estacionBernal = new Coordenada(-34.70923574985992, -58.28096157357436);
        assertThrows(UbicacionNoEncontradaException.class, () -> {
            mediumService.mover(lolo.getId(), estacionBernal.latitud(), estacionBernal.longitud());
        });
    }

    @Test
    void testMoverMediumInexistenteFalla() {
        assertThrows(MediumNoEncontradoException.class, () -> {
            mediumService.mover((long) -1, coordenada1.latitud(), coordenada1.longitud());
        });
    }

    @AfterEach
    void cleanUp(){
        testService.cleanUp();
    }
}