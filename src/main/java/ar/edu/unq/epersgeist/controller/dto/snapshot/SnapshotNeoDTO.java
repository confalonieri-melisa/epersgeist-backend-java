package ar.edu.unq.epersgeist.controller.dto.snapshot;

import ar.edu.unq.epersgeist.persistencia.dto.ConexionesNeoDTO;
import ar.edu.unq.epersgeist.persistencia.snapshot.SnapshotNeo;

import java.util.List;

public record SnapshotNeoDTO(List<ConexionesNeoDTO> ubicaciones) {

    public static SnapshotNeoDTO desdeModelo(SnapshotNeo neo) {
        return new SnapshotNeoDTO(neo.ubicaciones());
    }
}
