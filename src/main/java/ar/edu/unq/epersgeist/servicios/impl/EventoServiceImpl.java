package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.persistencia.repository.EventoRepository;
import ar.edu.unq.epersgeist.servicios.EventoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoServiceImpl implements EventoService {
    private final EventoRepository eventoRepository;

    public EventoServiceImpl(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @Override
    public Evento crear(Evento evento) {
        return eventoRepository.crear(evento);
    }

    @Override
    public Evento recuperar(String eventoId) {
        eventoRepository.verificarSiExisteEvento(eventoId);
        return eventoRepository.recuperar(eventoId);
    }

    @Override
    public List<Evento> recuperarTodos() {
        return eventoRepository.recuperarTodos();
    }

    @Override
    public void actualizar(Evento evento) {
        eventoRepository.verificarSiExisteEvento(evento.getId());
        eventoRepository.actualizar(evento);
    }

    @Override
    public void eliminar(String eventoId) {
        eventoRepository.verificarSiExisteEvento(eventoId);
        eventoRepository.eliminar(eventoId);
    }
}
