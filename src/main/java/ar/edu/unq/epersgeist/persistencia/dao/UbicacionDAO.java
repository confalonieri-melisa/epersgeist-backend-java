package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Ubicacion;

public interface UbicacionDAO {
    Ubicacion crear(Ubicacion ubicacion);
    void eliminar(Ubicacion ubicacion);
    void eliminarTodos();
}
