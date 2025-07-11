package ar.edu.unq.epersgeist;

import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Cementerio;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Santuario;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import ar.edu.unq.epersgeist.servicios.RealidadService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import ar.edu.unq.epersgeist.servicios.impl.MediumServiceImpl;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.List;

@SpringBootTest
@Import(TestServiceConfig.class)
public class DataLoader {
    @Autowired
    private RealidadService realidadService;
    @Autowired
    private MediumServiceImpl mediumService;
    @Autowired
    private EspirituService espirituService;
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private TestServiceImpl testService;

    private Coordenada coordenada1 = new Coordenada(0.0, 0.0);
    private Coordenada coordenada2 = new Coordenada(0.0, 0.0494);
    private Coordenada coordenada3 = new Coordenada(0.0261, 0.0247);
    private List<Coordenada> coordenadasDostrece = List.of(coordenada1, coordenada2, coordenada3);
    private Ubicacion dostrece = new Cementerio("Aula 213", 70, coordenadasDostrece);

    private Coordenada coordenada4 = new Coordenada(50.0, 60.0);
    private Coordenada coordenada5 = new Coordenada(70.0, 80.0);
    private Coordenada coordenada6 = new Coordenada(70.0, -80.0);
    private List<Coordenada> coordenadasTreintaysieteb = List.of(coordenada4, coordenada5, coordenada6);
    private Ubicacion treintaysieteb = new Cementerio("Aula 37b", 30, coordenadasTreintaysieteb);

    private Coordenada coordenada7 = new Coordenada(-58.282846981380715,-34.707784469468436);
    private Coordenada coordenada8 = new Coordenada(-58.28239010228698,-34.70848734713954);
    private Coordenada coordenada9 = new Coordenada(-58.281254431395524,-34.70767179386624);
    private List<Coordenada> coordenadasSesenta = List.of(coordenada7, coordenada8, coordenada9);
    private Ubicacion sesenta = new Santuario("Aula 60", 40, coordenadasSesenta);

    // 10 angelicales, 14 demoníacos
    private Espiritu crowley = new Demoniaco("Crowley", dostrece, coordenada2);
    private Espiritu castiel = new Angelical("Castiel", dostrece, coordenada3);
    private Espiritu git = new Demoniaco("Git", dostrece, coordenada2);
    private Espiritu aziraphale = new Angelical("Aziraphale", dostrece, coordenada3);
    private Espiritu yokai = new Demoniaco("Yokai", dostrece, coordenada2);
    private Espiritu duskull = new Demoniaco("Duskull", dostrece, coordenada3);
    private Espiritu phantump = new Angelical("Phantump", dostrece, coordenada2);
    private Espiritu mimikyu = new Angelical("Mimikyu", dostrece, coordenada3);
    private Espiritu banette = new Demoniaco("Banette", dostrece, coordenada3);
    private Espiritu dreepy = new Demoniaco("Dreepy", dostrece, coordenada2);
    private Espiritu deogen = new Demoniaco("Deogen", dostrece, coordenada3);
    private Espiritu cuis = new Angelical("Cuis-University", dostrece, coordenada2);
    private Espiritu jellicent = new Angelical("Jellicent", dostrece, coordenada3);
    private Espiritu myrtle = new Angelical("Myrtle", dostrece, coordenada2);
    private Espiritu casper = new Angelical("Casper", dostrece, coordenada3);
    private Espiritu chupacabras = new Demoniaco("Chupacabras", dostrece, coordenada3);
    private Espiritu gengar = new Demoniaco("Gengar", dostrece, coordenada2);
    private Espiritu bezos = new Demoniaco("Bezos", dostrece, coordenada3);
    private Espiritu corsola = new Angelical("Corsola", dostrece, coordenada3);
    private Espiritu decidueye = new Demoniaco("Decidueye", dostrece, coordenada2);
    private Espiritu elon = new Demoniaco("Elon", dostrece, coordenada2);
    private Espiritu mawile = new Demoniaco("Mawile", dostrece, coordenada3);
    private Espiritu postman = new Demoniaco("Postman", dostrece, coordenada3);
    private Espiritu skeledirge = new Angelical("Skeledirge", dostrece, coordenada2);

    private Medium lolo = new Medium("Lolo", 100, 10, dostrece, coordenada3);
    private Medium olol = new Medium("Olol", 100, 10, dostrece, coordenada3);
    private Medium fabi = new Medium("Fabi", 100, 10, dostrece, coordenada1);
    private Medium tobi = new Medium("Tobi", 500, 350, sesenta, coordenada7);
    private Medium ivar = new Medium("Ivar", 500, 350, sesenta, coordenada8);
    private Medium ale = new Medium("Ale", 1000, 900, sesenta, coordenada9);
    private Medium male = new Medium("Male", 1000, 900, sesenta, coordenada7);
    private Medium pancho = new Medium("Pancho", 100, 50, treintaysieteb, coordenada4);
    private Medium iancho = new Medium("Iancho", 200, 100, treintaysieteb, coordenada5);
    private Medium tom = new Medium("Tom", 100, 50, treintaysieteb, coordenada6);
    private Medium tomi = new Medium("Tomi", 100, 50, treintaysieteb, coordenada6);
    private Medium mate = new Medium("Mate", 100, 50, treintaysieteb, coordenada6);
    private Medium luqui = new Medium("Luqui", 100, 50, treintaysieteb, coordenada6);
    private Medium valen = new Medium("Valen", 100, 50, treintaysieteb, coordenada6);
    private Medium gachi = new Medium("Gachi", 100, 50, treintaysieteb, coordenada6);
    private Medium pachi = new Medium("Pachi", 100, 50, treintaysieteb, coordenada6);

    @Test
    void cargaDeDatos() {
        ubicacionService.crear(dostrece);
        ubicacionService.crear(treintaysieteb);
        ubicacionService.crear(sesenta);

        espirituService.crear(crowley);
        espirituService.crear(castiel);
        espirituService.crear(git);
        espirituService.crear(aziraphale);
        espirituService.crear(yokai);
        espirituService.crear(duskull);
        espirituService.crear(phantump);
        espirituService.crear(mimikyu);
        espirituService.crear(banette);
        espirituService.crear(dreepy);
        espirituService.crear(deogen);
        espirituService.crear(cuis);
        espirituService.crear(jellicent);
        espirituService.crear(myrtle);
        espirituService.crear(casper);
        espirituService.crear(chupacabras);
        espirituService.crear(gengar);
        espirituService.crear(bezos);
        espirituService.crear(corsola);
        espirituService.crear(decidueye);
        espirituService.crear(elon);
        espirituService.crear(mawile);
        espirituService.crear(postman);
        espirituService.crear(skeledirge);

        mediumService.crear(lolo);
        mediumService.crear(olol);
        mediumService.crear(fabi);
        mediumService.crear(tobi);
        mediumService.crear(ivar);
        mediumService.crear(ale);
        mediumService.crear(male);
        mediumService.crear(pancho);
        mediumService.crear(iancho);
        mediumService.crear(tom);
        mediumService.crear(tomi);
        mediumService.crear(mate);
        mediumService.crear(luqui);
        mediumService.crear(valen);
        mediumService.crear(gachi);
        mediumService.crear(pachi);

        RealidadParalela realidadParalelaA = espirituService.dominar(castiel.getId(), crowley.getId());
        realidadService.simularDominar(realidadParalelaA, bezos, elon);

        espirituService.dominar(git.getId(), postman.getId());
        espirituService.dominar(chupacabras.getId(), elon.getId());
        RealidadParalela realidadParalelaB = espirituService.dominar(gengar.getId(), mimikyu.getId());
        realidadService.simularDominar(realidadParalelaB, git, decidueye);
        realidadService.simularDominar(realidadParalelaB, postman, git);
        realidadService.simularDominar(realidadParalelaB, skeledirge, dreepy);
        realidadService.simularDominar(realidadParalelaB, mawile, corsola);
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}
