package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Santuario;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Import(TestServiceConfig.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CentralityTest {
    @Autowired
    private UbicacionService ubicacionService;
    @Autowired
    private TestServiceImpl testService;
    @Autowired
    private DataService dataService;
    @Autowired
    private ApplicationContext applicationContext;

    private Ubicacion a;
    private Ubicacion b;
    private Ubicacion c;
    private Ubicacion d;
    private Ubicacion e;

    @BeforeEach
    void prepare() {
        a = new Santuario("a", 10);
        b = new Santuario("b", 20);
        c = new Santuario("c", 30);
        d = new Santuario("d", 40);
        e = new Santuario("e", 50);

        ubicacionService.crear(a);
        ubicacionService.crear(b);
        ubicacionService.crear(c);
        ubicacionService.crear(d);
        ubicacionService.crear(e);
    }

    @Test
    void testAlgoritmoClosenessCentralityUbicacionesConectadas() {
        ubicacionService.conectar(a.getId(), b.getId());
        ubicacionService.conectar(b.getId(), a.getId());
        ubicacionService.conectar(a.getId(), c.getId());
        ubicacionService.conectar(c.getId(), a.getId());
        ubicacionService.conectar(b.getId(), c.getId());
        ubicacionService.conectar(c.getId(), b.getId());
        ubicacionService.conectar(c.getId(), d.getId());
        ubicacionService.conectar(d.getId(), c.getId());
        ubicacionService.conectar(b.getId(), d.getId());
        ubicacionService.conectar(d.getId(), b.getId());
        ubicacionService.conectar(d.getId(), e.getId());
        ubicacionService.conectar(e.getId(), d.getId());
        ubicacionService.conectar(b.getId(), e.getId());
        ubicacionService.conectar(e.getId(), b.getId());

        var ids = List.of(a.getId(), b.getId(), c.getId(), d.getId(), e.getId());
        var ubicacionCentrality = ubicacionService.closenessOf(ids);

        assertEquals(b.getId(), ubicacionCentrality.get(1).ubicacion().getId());
        assertEquals(0.25, ubicacionCentrality.get(1).closeness());

        assertEquals(e.getId(), ubicacionCentrality.get(4).ubicacion().getId());
        assertEquals(0.16666666666666666, ubicacionCentrality.get(4).closeness());
    }

    @Test
    void crear100UbicacionesYConectarlas() {
        DataSource dataSource = applicationContext.getBean(DataSource.class);
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        String sql = """
        WITH inserted AS (
            INSERT INTO ubicacion (tipo, nombre, flujo_de_energia, created_at, updated_at, deleted)
            SELECT
                'Cementerio',
                'Ubicacion n° ' || gs,
                50,
                now(),
                now(),
                false
            FROM generate_series(0, 99) AS gs
            RETURNING id
        )
        SELECT id FROM inserted ORDER BY id ASC LIMIT 1;
        """;

        Long primerId = jdbcTemplate.queryForObject(sql, Long.class);

        dataService.crear100UbicacionesNEO(primerId);
        dataService.conectar100ubicacionesA10UbicacionesAleatorias(primerId);

    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}


