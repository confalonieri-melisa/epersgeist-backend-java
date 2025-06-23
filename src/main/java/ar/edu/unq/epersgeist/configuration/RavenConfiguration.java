package ar.edu.unq.epersgeist.configuration;

import net.ravendb.client.documents.DocumentStore;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.session.IDocumentSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RavenConfiguration {

    @Bean
    public IDocumentStore documentStore() {
        DocumentStore store = new DocumentStore(
                new String[]{"http://127.0.0.1:8081"},
                "raven-db"
        );
        store.initialize();
        return store;
    }

    @Bean
    public IDocumentSession documentSession(IDocumentStore store) {
        return store.openSession();
    }
}