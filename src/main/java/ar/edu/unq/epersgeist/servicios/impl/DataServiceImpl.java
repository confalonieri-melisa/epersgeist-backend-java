package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.persistencia.dao.UbicacionNeoDAO;
import ar.edu.unq.epersgeist.servicios.DataService;
import jakarta.transaction.Transactional;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Session;
import org.neo4j.driver.Values;
import javax.sql.DataSource;

@Transactional
@Service
public class DataServiceImpl implements DataService {

    private final UbicacionNeoDAO ubicacionNeoDAO;
    private final Driver driver;
    private final JdbcTemplate jdbcTemplate;

    public DataServiceImpl(UbicacionNeoDAO ubicacionNeoDAO, JdbcTemplate jdbcTemplate) {
        this.ubicacionNeoDAO = ubicacionNeoDAO;
        this.driver = GraphDatabase.driver("bolt://localhost:7687", AuthTokens.basic("neo4j", "rootroot"));
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Long crear100UbicacionesSQL() {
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

        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    @Override
    public void crear100UbicacionesYConectarlasNEO(Long idInicial) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> {
                String query = """
                        UNWIND range(0, 99) AS i
                        MERGE (a:Ubicacion {idSQL: $inicio + i})
                        SET a.nombre = 'Ubicacion n° ' + toString(i),
                            a.flujoDeEnergia = 50
                        """;
                tx.run(query, Values.parameters(
                        "inicio", idInicial,
                        "fin", idInicial + 99
                ));
                return null;
            });
        } catch (Exception e) {
            throw new RuntimeException("Error al crear ubicaciones en Neo4j", e);
        }
        driver.close();
        this.conectar100ubicacionesAUbicacionesAleatorias(idInicial);
    }

    private void conectar100ubicacionesAUbicacionesAleatorias(Long idInicial) {
        for (Long i = idInicial; i < 100+idInicial; i++) {
            conectarHardcodeadoAUbicaciones(Long.valueOf(i), idInicial);
        }
    }

    private void conectarHardcodeadoAUbicaciones(Long idOrigen, Long idInicial) {
        int cantConexionesMax = RandomUtils.nextInt(1, 20);

        for (int i = 0; i < cantConexionesMax; i++) {
            var idDestinoRand = RandomUtils.nextLong(0, 100)+idInicial;
            if (idDestinoRand != idOrigen) {
                ubicacionNeoDAO.conectar(idOrigen, idDestinoRand);
            }
        }
    }
}
