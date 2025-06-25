package ar.edu.unq.epersgeist.controller.dto.snapshot;

import ar.edu.unq.epersgeist.persistencia.snapshot.Snapshot;

public record SnapshotResponseDTO(SnapshotSQLDTO sql, SnapshotNeoDTO neo, SnapshotMongoDTO mongo) {

    public static SnapshotResponseDTO desdeModelo(Snapshot snapshot) {
        return new SnapshotResponseDTO(
                SnapshotSQLDTO.desdeModelo(snapshot.getSql()),
                SnapshotNeoDTO.desdeModelo(snapshot.getNeo()),
                SnapshotMongoDTO.desdeModelo(snapshot.getMongo())
        );
    }
}
