package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.configuration.index.EspiritusPorTipoDominante;
import ar.edu.unq.epersgeist.configuration.index.EventoPorTipo;
import ar.edu.unq.epersgeist.exception.NoExisteEstadoPrevioException;
import ar.edu.unq.epersgeist.exception.RealidadNoEncontradaException;
import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.persistencia.mapper.EspirituMapper;
import ar.edu.unq.epersgeist.persistencia.repository.EventoRepository;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.operations.DeleteByQueryOperation;
import net.ravendb.client.documents.queries.IndexQuery;
import net.ravendb.client.documents.session.IDocumentSession;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Repository
public class RealidadRepositoryImpl implements RealidadRepository {
    private IDocumentStore store;
    private EspirituMapper espirituMapper;
    private EventoRepository eventoRepository;

    public RealidadRepositoryImpl(IDocumentStore store, EspirituMapper espirituMapper, EventoRepository eventoRepository) {
        this.store = store;
        this.espirituMapper = espirituMapper;
        this.eventoRepository = eventoRepository;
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
            session.store(realidad, realidad.getId());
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
            if(realidadId == null || !session.advanced().exists(realidadId)) {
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

    @Override
    public RealidadParalela bifurcarRealidad(Espiritu dominante, Espiritu dominado, List<Espiritu> espiritus) {
        Evento evento = Evento.crearTrigger(dominante, dominado);
        eventoRepository.crear(evento);

        var espiritusRaven = espirituMapper.toRavenList(espiritus);
        RealidadParalela realidad = new RealidadParalela(evento, espiritusRaven);

        return this.crear(realidad);
    }

    @Override
    public int contarInfluenciaEnEspiritus(String realidadId, String tipoDominante) {
        try (IDocumentSession session = store.openSession()) {
            List<EspiritusPorTipoDominante.Resultado> resultados = session
                    .query(EspiritusPorTipoDominante.Resultado.class, EspiritusPorTipoDominante.class)
                    .whereEquals("realidadId", realidadId)
                    .whereEquals("tipoDominante", tipoDominante)
                    .toList();

            return resultados.isEmpty() ? 0 : resultados.getFirst().getCount();
        }
    }

    @Override
    public int contarInfluenciaEnEventosWhatIf(String realidadId, String tipoDominante) {
        try (IDocumentSession session = store.openSession()) {
            var sufijo = tipoDominante.substring(0,3).toUpperCase();

            List<EventoPorTipo.Resultado> resultados = session
                    .query(EventoPorTipo.Resultado.class, EventoPorTipo.class)
                    .whereEquals("realidadId", realidadId)
                    .whereStartsWith("tipo", "WHAT_IF")
                    .whereEndsWith("tipo", sufijo)
                    .toList();

            return resultados.isEmpty() ? 0 : resultados.getFirst().getCount();
        }
    }

    @Override
    public List<RealidadParalela> lineaTemporal(String realidadId) {
        try (IDocumentSession session = store.openSession()) {
            return session.advanced().revisions().getFor(RealidadParalela.class, realidadId);
        }
    }

    @Override
    public RealidadParalela restaurarEstadoPrevio(String realidadId) {
        var lineaTemporal = this.lineaTemporal(realidadId);

        if (lineaTemporal.size() == 1) {
            throw new NoExisteEstadoPrevioException(realidadId);
        }

        var estadoPrevio = lineaTemporal.get(1);
        this.actualizar(estadoPrevio);

        return estadoPrevio;
    }

    @Override
    public LocalDateTime ultimaModificacion(String realidadId) {
        try (IDocumentSession session = store.openSession()) {
            var metadata = session.advanced().revisions().getMetadataFor(realidadId);

            var ultima = metadata.getFirst().get("@last-modified").toString();
            var instant = Instant.parse(ultima).atZone(ZoneId.of("UTC-03:00"));

            return instant.toLocalDateTime();
        }
    }
}
