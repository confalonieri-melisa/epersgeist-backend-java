package ar.edu.unq.epersgeist.controller.dto.snapshot;

import ar.edu.unq.epersgeist.controller.dto.ubicacion.PosicionResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.UbicacionMongoDTO;
import ar.edu.unq.epersgeist.persistencia.snapshot.SnapshotMongo;

import java.util.List;
import java.util.stream.Collectors;

public record SnapshotMongoDTO(List<UbicacionMongoDTO> ubicaciones, List<PosicionResponseDTO> posicionesEspiritus, List<PosicionResponseDTO> posicionesMediums) {

    public static SnapshotMongoDTO desdeModelo(SnapshotMongo mongo) {
        return new SnapshotMongoDTO(
                mongo.ubicaciones().stream().map(UbicacionMongoDTO::desdeModelo).collect(Collectors.toList()),
                mongo.posicionesEspiritus().stream().map(PosicionResponseDTO::desdeModelo).collect(Collectors.toList()),
                mongo.posicionesMediums().stream().map(PosicionResponseDTO::desdeModelo).collect(Collectors.toList())
        );
    }
}