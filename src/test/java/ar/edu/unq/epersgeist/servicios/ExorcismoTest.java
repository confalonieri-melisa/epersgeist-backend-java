package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.modelo.exception.ExorcistaSinAngelesException;
import ar.edu.unq.epersgeist.modelo.randomizador.RandomSingleton;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateEspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExorcismoTest {
    private RandomSingleton randomSingleton;
    private UbicacionServiceImpl ubicacionService;
    private MediumServiceImpl mediumService;
    private EspirituServiceImpl espirituService;

    private Ubicacion dostrece;

    private Medium lolo;
    private Espiritu aziraphale;

    private Medium olol;
    private Espiritu git;

    @BeforeEach
    void setUp() {
        randomSingleton = RandomSingleton.getInstance();

        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO());
        mediumService = new MediumServiceImpl(new HibernateMediumDAO(), new HibernateEspirituDAO());
        espirituService = new EspirituServiceImpl(new HibernateEspirituDAO());

        dostrece = new Ubicacion("dostrece");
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
//         ______________________________________
//         | Angeles    | nivConex   | Penaliza |
//         ______________________________________
//         | aziraphale |    2+28    |   15     |
//         | castiel    |    y       |          |
//         | boo        |    z       |          |
//         ______________________________________
//         | Demonios  | nivConex   |
//         __________________________
//         |    git    |    2+18    |
//         |  crowley  |    40      |
//         __________________________
    }

    @Test
    void testOlolIntentaExorcizarALoloPeroNoTieneAngeles(){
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
    void testVerQueUnAngelPegaSuRandomMasNivConexion(){
        randomSingleton.setFakeRandom(7, 25);

        espirituService.conectar(aziraphale.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Espiritu gitActualizado = espirituService.recuperar(git.getId());
        Espiritu azActualizado = espirituService.recuperar(aziraphale.getId());

        assertEquals(5, gitActualizado.getNivelDeConexion());
        assertEquals(30, azActualizado.getNivelDeConexion());
        assertEquals(olol.getId(), gitActualizado.getMedium().getId());
    }

    @Test
    void testVerQueUnDemonioDefiende5(){
        randomSingleton.setFakeRandom(7, 90);

        espirituService.conectar(aziraphale.getId(), lolo);
        espirituService.conectar(git.getId(), olol);

        mediumService.exorcizar(lolo.getId(), olol.getId());

        Espiritu gitActualizado = espirituService.recuperar(git.getId());
        Espiritu azActualizado = espirituService.recuperar(aziraphale.getId());

        assertEquals(20, gitActualizado.getNivelDeConexion());
        assertEquals(25, azActualizado.getNivelDeConexion());
        assertEquals(lolo.getId(), azActualizado.getMedium().getId());
    }

    @AfterEach
    void cleanUp() {
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}