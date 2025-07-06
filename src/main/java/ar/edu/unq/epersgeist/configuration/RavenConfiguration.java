package ar.edu.unq.epersgeist.configuration;

import ar.edu.unq.epersgeist.configuration.index.EspiritusPorTipoDominante;
import ar.edu.unq.epersgeist.configuration.index.EventoPorTipo;
import net.ravendb.client.documents.DocumentStore;
import net.ravendb.client.documents.IDocumentStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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

        return store;
    }
}