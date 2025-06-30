package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

import java.util.List;

public interface EventoRepository {
    Evento crear(Evento evento);
    Evento recuperar(String eventoId);
    List<Evento> recuperarTodos();
    void actualizar(Evento evento);
    void eliminar(String eventoId);
    void verificarSiExisteEvento(String eventoId);
    void deleteAll();
}
