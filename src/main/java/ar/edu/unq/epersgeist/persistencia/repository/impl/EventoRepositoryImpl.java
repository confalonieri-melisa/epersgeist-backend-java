package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.EventoNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.persistencia.repository.EventoRepository;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.operations.DeleteByQueryOperation;
import net.ravendb.client.documents.queries.IndexQuery;
import net.ravendb.client.documents.session.IDocumentSession;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EventoRepositoryImpl implements EventoRepository {
    private IDocumentStore store;

    public EventoRepositoryImpl(IDocumentStore store) {
        this.store = store;
    }

    @Override
    public Evento crear(Evento evento) {
        try(IDocumentSession session = store.openSession()) {
            session.store(evento);
            session.saveChanges();
            return evento;
        }
    }

    @Override
    public Evento recuperar(String eventoId) {
        try(IDocumentSession session = store.openSession()) {
            return session.load(Evento.class, eventoId);
        }
    }

    @Override
    public List<Evento> recuperarTodos() {
        try(IDocumentSession session = store.openSession()) {
            return session.query(Evento.class).toList();
        }
    }

    @Override
    public void actualizar(Evento evento) {
        try(IDocumentSession session = store.openSession()) {
            session.store(evento, evento.getId());
            session.saveChanges();
        }
    }

    @Override
    public void eliminar(String eventoId) {
        try(IDocumentSession session = store.openSession()) {
            session.delete(eventoId);
            session.saveChanges();
        }
    }

    @Override
    public void verificarSiExisteEvento(String eventoId) {
        try(IDocumentSession session = store.openSession()) {
            if(eventoId == null || !session.advanced().exists(eventoId)) {
                throw new EventoNoEncontradoException(eventoId);
            }
        }
    }

    @Override
    public void deleteAll() {
        try (IDocumentSession session = store.openSession()) {
            store.operations().send(new DeleteByQueryOperation(new IndexQuery("from eventoConectars")));
            store.operations().send(new DeleteByQueryOperation(new IndexQuery("from eventoExorcizars")));
            session.delete("Raven/Hilo/eventoConectars");
            session.delete("Raven/Hilo/eventoExorcizars");
            session.saveChanges();
        }
    }
}
