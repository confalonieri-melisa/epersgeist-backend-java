package ar.edu.unq.epersgeist.controller.dto.snapshot;

import ar.edu.unq.epersgeist.controller.dto.espiritu.SimpleEspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.medium.SimpleMediumResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.SimpleUbicacionResponseDTO;
import ar.edu.unq.epersgeist.persistencia.snapshot.SnapshotSQL;

import java.util.List;
import java.util.stream.Collectors;

public record SnapshotSQLDTO(List<SimpleEspirituResponseDTO> espiritus, List<SimpleMediumResponseDTO> mediums, List<SimpleUbicacionResponseDTO> ubicaciones ) {

    public static SnapshotSQLDTO desdeModelo(SnapshotSQL sql) {
        return new SnapshotSQLDTO(
                sql.espiritus().stream().map(SimpleEspirituResponseDTO::desdeModelo).collect(Collectors.toList()),
                sql.mediums().stream().map(SimpleMediumResponseDTO::desdeModelo).collect(Collectors.toList()),
                sql.ubicaciones().stream().map(SimpleUbicacionResponseDTO::desdeModelo).collect(Collectors.toList())
        );
    }
}
