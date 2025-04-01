package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Ubicacion;

public interface UbicacionService {
    Ubicacion crear(Ubicacion ubicacion);
    void eliminar(Ubicacion ubicacion);
    void eliminarTodos();
}
