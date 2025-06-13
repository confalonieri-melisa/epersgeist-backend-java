package ar.edu.unq.epersgeist.persistencia.snapshot;

import ar.edu.unq.epersgeist.persistencia.ConexionesNeoDTO;

import java.util.List;

public record SnapshotNeo(List<ConexionesNeoDTO> ubicaciones) {
}
