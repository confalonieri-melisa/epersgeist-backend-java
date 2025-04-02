package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

import java.util.List;

public interface UbicacionService {
    Ubicacion crear(Ubicacion ubicacion);
    List<Ubicacion> recuperarTodos();
    void eliminar(Ubicacion ubicacion);
    void eliminarTodos();
}
