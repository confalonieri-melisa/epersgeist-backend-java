package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.MismoIdException;
import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.exception.ExorcistaSinAngelesException;
import ar.edu.unq.epersgeist.exception.MediumsEnDistintasUbicacionesException;
import ar.edu.unq.epersgeist.modelo.randomizador.RandomSingleton;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.testService.TestService;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Import(TestServiceConfig.class)
class ExorcismoTest {
    private RandomSingleton randomSingleton;
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private MediumServiceImpl mediumService;
    @Autowired
    private EspirituService espirituService;
    @Autowired
    private TestService testService;

    private Ubicacion dostrece;

    private Medium lolo;
    private Espiritu aziraphale;
    private Espiritu boo;
    private Espiritu castiel;
    private Espiritu mimikyu;

    private Medium olol;
    private Espiritu git;
    private Espiritu crowley;
    private Espiritu deogen;
    private Espiritu cuis;

    @BeforeEach
    void setUp() {
        randomSingleton = RandomSingleton.getInstance();

        dostrece = new Cementerio("dostrece", 40);
        ubicacionService.crear(dostrece);

        lolo = new Medium("Lolo", 100, 10, dostrece);
        mediumService.crear(lolo);

        olol = new Medium("Evil Lolo", 100, 10, dostrece);
        mediumService.crear(olol);

        aziraphale = new Angelical("Aziraphale", dostrece);
        aziraphale.setNivelDeConexion(28);
        espirituService.crear(aziraphale);

        git = new Demoniaco("Octocat", dostrece);
        git.setNivelDeConexion(18);
        espirituService.crear(git);

        boo = new Angelical("Boo", dostrece);
        boo.setNivelDeConexion(38);
        espirituService.crear(boo);

        castiel = new Angelical("Castiel", dostrece);
        castiel.setNivelDeConexion(88);
        espirituService.crear(castiel);

        crowley = new Demoniaco("Crowley", dostrece);
        crowley.setNivelDeConexion(28);
        espirituService.crear(crowley);

        mimikyu = new Angelical("Mimikyu", dostrece);
        mimikyu.setNivelDeConexion(58);
        espirituService.crear(mimikyu);

        deogen = new Demoniaco("Deogen", dostrece);
        deogen.setNivelDeConexion(78);
        espirituService.crear(deogen);

        cuis = new Angelical("Cuis-University", dostrece);
        cuis.setNivelDeConexion(2);
        espirituService.crear(cuis);

//    decidimos utilizar el setter para dejar mas claro los casos que estamos probando
//         ______________________________________
//         | Angeles    | nivConex   | Penaliza |
//         ______________________________________
//         | aziraphale |  2+28      |   15     |
//         | castiel    |  2+88      |   45     |
//         | boo        |  2+38      |   20     |
//         | mimikyu    |  2+58      |   30     |
//         | cuis       |  2+2       |   2      |
//         ______________________________________
//         | Demonios  | nivConex   |
//         __________________________
//         |    git    |    2+18    |
//         |  crowley  |    2+28    |
//         |  deogen   |    2+78    |
//         __________________________
    }

    @Test
    void testLoloIntentaExorcizarAOlolPeroNoTieneAngeles(){
        assertThrows(ExorcistaSinAngelesException.class, () ->
                mediumService.exorcizar(lolo.getId(), olol.getId()));
    }

    @Test
    void testLoloIntentaExorcizarAOlolPeroNoTieneDemoniosEntoncesNoPasaNada(){
        espirituService.conectar(aziraphale.getId(), lolo);
        int cantidadDeEspiritusOlol = olol.getEspiritus().size();
        int cantidadDeEspiritusLolo = lolo.getEspiritus().size();

        mediumService.exorcizar(lolo.getId(), olol.getId());
        Espiritu azActualizado = lolo.getEspiritus().iterator().next();

        assertEquals(cantidadDeEspiritusOlol, olol.getEspiritus().size());
        assertEquals(cantidadDeEspiritusLolo, lolo.getEspiritus().size());
        assertEquals(30, azActualizado.getNivelDeConexion());
    }

    @Test
    void testUnDemonioEsPenalizado(){
        List<Integer> rollsAtaque = List.of(7);
        List<Integer> rollsDefensa = List.of(25);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(aziraphale.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());
        Optional<Espiritu> azActualizado = espirituService.recuperar(aziraphale.getId());

        assertEquals(5, gitActualizado.get().getNivelDeConexion());
        assertEquals(30, azActualizado.get().getNivelDeConexion());
        assertEquals(olol.getId(), gitActualizado.get().getMedium().getId());
    }

    @Test
    void testUnAngelEsPenalizado(){
        List<Integer> rollsAtaque = List.of(7);
        List<Integer> rollsDefensa = List.of(90);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(aziraphale.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());
        Optional<Espiritu> azActualizado = espirituService.recuperar(aziraphale.getId());

        assertEquals(20, gitActualizado.get().getNivelDeConexion());
        assertEquals(25, azActualizado.get().getNivelDeConexion());
        assertEquals(lolo.getId(), azActualizado.get().getMedium().getId());
    }

    @Test
    void testEnCasoDeEmpateDefensaAtaqueGanaElDemonio() {
        List<Integer> rollsAtaque = List.of(5);
        List<Integer> rollsDefensa = List.of(35);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(aziraphale.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());
        Optional<Espiritu> azActualizado = espirituService.recuperar(aziraphale.getId());

        assertEquals(20, gitActualizado.get().getNivelDeConexion());
        assertEquals(25, azActualizado.get().getNivelDeConexion());
    }

    @Test
    //1vs1
    void testExorcismoEsExitosoYSeDesvinculaDemonio(){
        List<Integer> rollsAtaque = List.of(10);
        List<Integer> rollsDefensa = List.of(5);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(boo.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());
        List<Espiritu> demoniosDeOlol = mediumService.espiritus(olol.getId());

        assertEquals(0, gitActualizado.get().getNivelDeConexion());
        assertTrue(demoniosDeOlol.isEmpty());
        assertTrue(gitActualizado.get().estaDesvinculado());
    }

    @Test
    void testOverkillDemonioPeroNoDaNegativo(){
        List<Integer> rollsAtaque = List.of(10);
        List<Integer> rollsDefensa = List.of(5);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(castiel.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());
        // overkill, nivel de conexion de git = -25
        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());

        assertEquals(0 , gitActualizado.get().getNivelDeConexion());
    }

    @Test
    void testTodosLosAngelesAtacanAlMismoDemonioQueNoFueDebilitadoALaPrimera() {
        List<Integer> rollsAtaque = List.of(10, 5);
        List<Integer> rollsDefensa = List.of(2);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(aziraphale.getId(), lolo);
        espirituService.conectar(boo.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());

        // el primer ataque lo deja en 5, el segundo lo deja en 0
        assertEquals(0 , gitActualizado.get().getNivelDeConexion());
    }

    @Test
    void testTodosLosAngelesAtacanExitosamenteATodosLosDemonios() {
        List<Integer> rollsAtaque = List.of(10, 6);
        List<Integer> rollsDefensa = List.of(2, 5);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(boo.getId(), lolo);
        espirituService.conectar(mimikyu.getId(), lolo);
        espirituService.conectar(git.getId(), olol);
        espirituService.conectar(crowley.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());
        Optional<Espiritu> crowActualizado = espirituService.recuperar(crowley.getId());

        assertEquals(0 , gitActualizado.get().getNivelDeConexion());
        assertEquals(0 , crowActualizado.get().getNivelDeConexion());
        assertTrue(gitActualizado.get().estaDesvinculado());
        assertTrue(crowActualizado.get().estaDesvinculado());
    }

    @Test
    void testExorcismoFallidoLosDemoniosGanan() {
        List<Integer> rollsAtaque = List.of(10, 6);
        List<Integer> rollsDefensa = List.of(90);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(boo.getId(), lolo);
        espirituService.conectar(mimikyu.getId(), lolo);
        espirituService.conectar(deogen.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> booActualizado = espirituService.recuperar(boo.getId());
        Optional<Espiritu> mimikyuActualizado = espirituService.recuperar(mimikyu.getId());

        assertEquals(35, booActualizado.get().getNivelDeConexion());
        assertEquals(55, mimikyuActualizado.get().getNivelDeConexion());
    }

    @Test
    void testLosAngelesTambienSeDesvinculanCuandoSuNivelLlegaA0() {
        List<Integer> rollsAtaque = List.of(6);
        List<Integer> rollsDefensa = List.of(99);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(cuis.getId(), lolo);
        espirituService.conectar(deogen.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> cuisActualizado = espirituService.recuperar(cuis.getId());

        assertEquals(0, cuisActualizado.get().getNivelDeConexion());
        assertTrue(cuisActualizado.get().estaDesvinculado());
    }

    @Test
    void testElExorcismoNoAfectaALosAngelesDelMediumExorcizado() {
        List<Integer> rollsAtaque = List.of(10);
        List<Integer> rollsDefensa = List.of(5);
        randomSingleton.setFakeRandom(rollsAtaque, rollsDefensa);

        espirituService.conectar(boo.getId(), lolo);
        espirituService.conectar(git.getId(), olol);
        espirituService.conectar(castiel.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Optional<Espiritu> gitActualizado = espirituService.recuperar(git.getId());
        Optional<Espiritu> castielActualizado = espirituService.recuperar(castiel.getId());
        List<Espiritu> espiritusDeOlol = mediumService.espiritus(olol.getId());

        assertEquals(0, gitActualizado.get().getNivelDeConexion());
        assertTrue(gitActualizado.get().estaDesvinculado());
        assertEquals(1, espiritusDeOlol.size());
        assertEquals(90, castielActualizado.get().getNivelDeConexion());
        assertEquals(castielActualizado.get().getId(), espiritusDeOlol.getFirst().getId());
    }

    @Test
    void testLoloIntentaExorcizarAPanchoPeroEstanEnDistintasUbicaciones() {
        Ubicacion sesenta = new Cementerio("sesenta", 40);
        ubicacionService.crear(sesenta);

        Medium pancho = new Medium("Pancho", 100, 25, sesenta);
        mediumService.crear(pancho);

        assertThrows(MediumsEnDistintasUbicacionesException.class, () ->
                mediumService.exorcizar(lolo.getId(), pancho.getId()));
    }

    @Test
    void testLoloNoPuedeExorcizarseASiMismo() {
        assertThrows(MismoIdException.class, () ->
                mediumService.exorcizar(lolo.getId(), lolo.getId()));
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}