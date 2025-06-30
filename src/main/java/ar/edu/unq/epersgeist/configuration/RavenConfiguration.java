package ar.edu.unq.epersgeist.configuration;

import ar.edu.unq.epersgeist.modelo.Evento;
import net.ravendb.client.documents.DocumentStore;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.conventions.DocumentConventions;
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
        return store;
    }
}