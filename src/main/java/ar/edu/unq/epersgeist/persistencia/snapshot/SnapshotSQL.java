package ar.edu.unq.epersgeist.persistencia.snapshot;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

import java.util.List;

public record SnapshotSQL(List<Espiritu> espiritus, List<Medium> mediums, List<Ubicacion> ubicaciones) {
}