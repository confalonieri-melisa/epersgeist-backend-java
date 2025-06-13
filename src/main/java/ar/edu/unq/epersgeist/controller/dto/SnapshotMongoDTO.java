package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.persistencia.PosicionDTO;
import ar.edu.unq.epersgeist.persistencia.snapshot.SnapshotMongo;

import java.util.List;
import java.util.stream.Collectors;

public record SnapshotMongoDTO(List<UbicacionMongoDTO> ubicaciones, List<PosicionDTO> posicionesEspiritus, List<PosicionDTO> posicionesMediums) {

    public static SnapshotMongoDTO desdeModelo(SnapshotMongo mongo) {
        return new SnapshotMongoDTO(
                mongo.ubicaciones().stream().map(UbicacionMongoDTO::desdeModelo).collect(Collectors.toList()),
                mongo.posicionesEspiritus(),
                mongo.posicionesMediums()
        );
    }
}