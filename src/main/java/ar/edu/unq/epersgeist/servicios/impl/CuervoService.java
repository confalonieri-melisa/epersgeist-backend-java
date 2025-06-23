package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Cuervo;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.session.IDocumentSession;
import org.springframework.stereotype.Service;

@Service
public class CuervoService {
    private final IDocumentStore store;

    public CuervoService(IDocumentStore store) {
        this.store = store;
    }

    public void agregarCuervo(Cuervo cuervo) {
        try(IDocumentSession session = store.openSession()) {
            session.store(cuervo);
            session.saveChanges();
        }
    }

    public Cuervo recuperarCuervo(String id) {
        try(IDocumentSession session = store.openSession()) {
            return session.load(Cuervo.class, id);
        }
    }

    public void eliminarCuervo(String id) {
        try (IDocumentSession session = store.openSession()) {
            Cuervo cuervo = session.load(Cuervo.class, id);
            if (cuervo != null) {
                session.delete(cuervo);
                session.saveChanges();
            }
        }
    }

}
