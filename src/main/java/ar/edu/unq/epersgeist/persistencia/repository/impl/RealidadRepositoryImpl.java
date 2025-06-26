package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.RealidadNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.persistencia.mapper.EspirituMapper;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.operations.DeleteByQueryOperation;
import net.ravendb.client.documents.queries.IndexQuery;
import net.ravendb.client.documents.session.IDocumentSession;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RealidadRepositoryImpl implements RealidadRepository {
    private IDocumentStore store;

    public RealidadRepositoryImpl(IDocumentStore store) {
        this.store = store;
    }

    @Override
    public RealidadParalela crear(RealidadParalela realidad) {
        try(IDocumentSession session = store.openSession()) {
            session.store(realidad);
            session.saveChanges();
            return realidad;
        }
    }

    @Override
    public RealidadParalela recuperar(String realidadId) {
        try(IDocumentSession session = store.openSession()) {
            return session.load(RealidadParalela.class, realidadId);
        }
    }

    @Override
    public List<RealidadParalela> recuperarTodos() {
        try(IDocumentSession session = store.openSession()) {
            return session.query(RealidadParalela.class).toList();
        }
    }

    @Override
    public void actualizar(RealidadParalela realidad) {
        try(IDocumentSession session = store.openSession()) {
            session.store(RealidadParalela.class, realidad.getId());
            session.saveChanges();
        }
    }

    @Override
    public void eliminar(String realidadId) {
        try(IDocumentSession session = store.openSession()) {
            session.delete(realidadId);
            session.saveChanges();
        }
    }

    @Override
    public void verificarSiExisteRealidad(String realidadId) {
        try(IDocumentSession session = store.openSession()) {
            if(!session.advanced().exists(realidadId)) {
                throw new RealidadNoEncontradaException(realidadId);
            }
        }
    }

    @Override
    public void deleteAll() {
        try (IDocumentSession session = store.openSession()) {
            store.operations().send(new DeleteByQueryOperation(new IndexQuery("from realidadParalelas")));
            session.delete("Raven/Hilo/realidadParalelas");
            session.saveChanges();
        }
    }
}
