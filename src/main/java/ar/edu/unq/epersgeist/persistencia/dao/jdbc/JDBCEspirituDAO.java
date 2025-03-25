package ar.edu.unq.epersgeist.persistencia.dao.jdbc;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public record JDBCEspirituDAO() implements EspirituDAO {

    public Espiritu crear(Espiritu espiritu) {
        return JDBCConnector.getInstance().execute(conn  -> {
            try {
                var ps = conn.prepareStatement("INSERT INTO espiritu (tipo, conexion, nombre) VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, espiritu.getTipo());
                ps.setInt(2, espiritu.getNivelDeConexion());
                ps.setString(3, espiritu.getNombre());
                ps.execute();
                var resultSet = ps.getGeneratedKeys();
                if (resultSet.next()) {
                    espiritu.setId(resultSet.getLong("id"));
                }
                return espiritu;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public Espiritu recuperar(Long idDelEspiritu) {
        return JDBCConnector.getInstance().execute( conn -> {
            try {
                var ps = conn.prepareStatement("SELECT * FROM espiritu WHERE id = ?");
                ps.setLong(1, idDelEspiritu);
                var resultSet = ps.executeQuery();
                Espiritu espiritu = null;
                while (resultSet.next()) {
                    if (espiritu != null) {
                        throw new RuntimeException(String.format("Existe mas de un espiritu con el id %s", idDelEspiritu));
                    }
                    espiritu = new Espiritu(
                            resultSet.getString("tipo"),
                            resultSet.getInt("conexion"),
                            resultSet.getString("nombre")
                    );
                    espiritu.setId(resultSet.getLong("id"));
                }
                return espiritu;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public List<Espiritu> recuperarTodos() { // select solo de ids para reutilizar recuperar
        List<Espiritu> espiritus = new ArrayList<Espiritu>();
        return JDBCConnector.getInstance().execute( conn -> {
            try {
                var ps = conn.prepareStatement("SELECT * FROM espiritu ORDER BY nombre ASC");
                var resultSet = ps.executeQuery();
                Espiritu espiritu = null;
                while (resultSet.next()) {
                    espiritu = new Espiritu(
                            resultSet.getString("tipo"),
                            resultSet.getInt("conexion"),
                            resultSet.getString("nombre")
                    );
                    espiritus.add(espiritu);
                }
                return espiritus;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void actualizar(Espiritu espiritu) {
        JDBCConnector.getInstance().execute(conn  -> {
            try {
                var ps = conn.prepareStatement("UPDATE espiritu SET tipo = ?, conexion = ?, nombre = ? WHERE id = ?");
                ps.setString(1, espiritu.getTipo());
                ps.setInt(2, espiritu.getNivelDeConexion());
                ps.setString(3, espiritu.getNombre());
                ps.setLong(4, espiritu.getId());
                return ps.execute();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void eliminar(Long idDelEspiritu) {
        JDBCConnector.getInstance().execute (conn -> {
            try {
                var ps = conn.prepareStatement("DELETE FROM espiritu WHERE id =  ? ");
                ps.setLong(1, idDelEspiritu);
                return ps.execute();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public JDBCEspirituDAO() {
        try {
            var uri = getClass().getClassLoader().getResource("createAll.sql").toURI();
            var initializeScript = Files.readString(Paths.get(uri));
            JDBCConnector.getInstance().execute(conn -> {
                try {
                    var ps = conn.prepareStatement(initializeScript);
                    return ps.execute();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}