package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

import java.util.List;

public interface MediumService {
    Medium crear(Medium medium);
    List<Medium> recuperarTodos();
    void eliminar(Medium medium);
    void eliminarTodos();
}
