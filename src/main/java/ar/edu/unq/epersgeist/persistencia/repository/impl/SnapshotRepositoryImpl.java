package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.persistencia.dao.SnapshotDAO;
import ar.edu.unq.epersgeist.persistencia.repository.SnapshotRepository;
import ar.edu.unq.epersgeist.persistencia.snapshot.Snapshot;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public class SnapshotRepositoryImpl implements SnapshotRepository {
    private final SnapshotDAO snapshotDAO;

    public SnapshotRepositoryImpl(SnapshotDAO snapshotDAO) {
        this.snapshotDAO = snapshotDAO;
    }

    @Override
    public void crear(Snapshot snapshot) {
        snapshotDAO.save(snapshot);
    }

    @Override
    public Optional<Snapshot> obtenerSnapshot(LocalDate fecha) {
        return snapshotDAO.findByFecha(fecha);
    }


}
