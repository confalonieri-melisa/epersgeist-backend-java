package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.persistencia.snapshot.Snapshot;

import java.time.LocalDate;
import java.util.Optional;

public interface SnapshotRepository {
    void crear(Snapshot snapshot);
    Optional<Snapshot> obtenerSnapshot(LocalDate fecha);
}
