package ar.edu.unq.epersgeist.persistencia.snapshot;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;

import java.util.List;

public record SnapshotSQL(List<Espiritu> espiritus, List<Medium> mediums, List<Ubicacion> ubicaciones) {
}