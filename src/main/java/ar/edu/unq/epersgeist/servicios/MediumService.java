package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Medium;

public interface MediumService {
    Medium crear(Medium medium);
    void eliminar(Medium medium);
    void eliminarTodos();
}
