package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.estadistica.ReporteSantuarioMasCorrupto;
import ar.edu.unq.epersgeist.persistencia.snapshot.Snapshot;

import java.time.LocalDate;

public interface EstadisticaService {
    ReporteSantuarioMasCorrupto santuarioCorrupto();
    void crearSnapshot();
    Snapshot obtenerSnapshot(LocalDate fecha);
}