package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Evento;

import java.util.List;

public interface EventoService {
    Evento crear(Evento evento);
    Evento recuperar(String eventoId);
    List<Evento> recuperarTodos();
    void actualizar(Evento evento);
    void eliminar(String eventoId);
}
