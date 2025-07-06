package ar.edu.unq.epersgeist.configuration;

import ar.edu.unq.epersgeist.configuration.index.EspiritusPorTipoDominante;
import ar.edu.unq.epersgeist.configuration.index.EventoPorTipo;
import net.ravendb.client.documents.DocumentStore;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.operations.revisions.ConfigureRevisionsOperation;
import net.ravendb.client.documents.operations.revisions.RevisionsCollectionConfiguration;
import net.ravendb.client.documents.operations.revisions.RevisionsConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class RavenConfiguration {

    @Bean
    public IDocumentStore documentStore() {
        DocumentStore store = new DocumentStore(
                new String[]{"http://localhost:8081"},
                "epersgeist"
        );
        store.initialize();

        new EspiritusPorTipoDominante().execute(store);
        new EventoPorTipo().execute(store);

        configureRevisions(store);

        return store;
    }

    private void configureRevisions(IDocumentStore store) {
        var realidadConfig = new RevisionsCollectionConfiguration();

        realidadConfig.setDisabled(false);
        realidadConfig.setMinimumRevisionAgeToKeep(java.time.Duration.ofDays(30));
        realidadConfig.setMinimumRevisionsToKeep(null);
        realidadConfig.setPurgeOnDelete(false);

        Map<String, RevisionsCollectionConfiguration> collections = new HashMap<>();
        collections.put("RealidadParalelas", realidadConfig);

        RevisionsConfiguration epersRevConfig = new RevisionsConfiguration();
        epersRevConfig.setCollections(collections);

        store.maintenance().send(new ConfigureRevisionsOperation(epersRevConfig));
    }
}