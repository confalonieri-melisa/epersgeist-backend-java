package ar.edu.unq.epersgeist.persistencia.snapshot;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@Builder
@Document("Snapshot")
public class Snapshot {
    @Id
    private String id;

    private SnapshotSQL sql;
    private SnapshotNeo neo;
    private SnapshotMongo mongo;

    @Indexed
    private LocalDate fecha;
}
