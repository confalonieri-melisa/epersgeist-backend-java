package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.modelo.exception.ExorcistaSinAngelesException;
import ar.edu.unq.epersgeist.modelo.randomizador.FakeRandom;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateEspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateMediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.impl.HibernateUbicacionDAO;
import ar.edu.unq.epersgeist.servicios.impl.EspirituServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.servicios.impl.UbicacionServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExorcismoTest {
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
        ubicacionService = new UbicacionServiceImpl(new HibernateUbicacionDAO(), new HibernateMediumDAO());
        mediumService = new MediumServiceImpl(new HibernateMediumDAO(), new HibernateEspirituDAO());
        espirituService = new EspirituServiceImpl(new HibernateEspirituDAO());

        dostrece = new Ubicacion("dostrece");
        ubicacionService.crear(dostrece);

        lolo = new Medium("Lolo", 100, 10, dostrece);
        mediumService.crear(lolo);

        olol = new Medium("Evil Lolo", 100, 10, dostrece);
        mediumService.crear(olol);

        aziraphale = new Angelical("Aziraphale", dostrece, new FakeRandom(7));
        aziraphale.setNivelDeConexion(28);
        espirituService.crear(aziraphale);

        git = new Demoniaco("Octocat", dostrece, new FakeRandom(25));
        git.setNivelDeConexion(20);
        espirituService.crear(git);
//         _____________________________________________
//         | Angeles    | nivConex   | Ataque| Penaliza |
//         _____________________________________________
//         | aziraphale |    2+28    |   37  |   15     |
//         | castiel    |    y    |     |
//         | boo        |    z    |     |
//         ______________________________
//         | Demonios  | nivConex | Def  |
//         _______________________________
//         |    git    |    20    |  25  |
//         |  crowley  |    40    |  ?  |
//         ______________________________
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

    @AfterEach
    void tearDown() {
        espirituService.eliminarTodos();
        mediumService.eliminarTodos();
        ubicacionService.eliminarTodos();
    }
}