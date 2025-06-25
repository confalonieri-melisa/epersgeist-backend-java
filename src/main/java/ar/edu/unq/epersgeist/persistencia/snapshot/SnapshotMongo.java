package ar.edu.unq.epersgeist.persistencia.snapshot;

import ar.edu.unq.epersgeist.persistencia.dto.PosicionDTO;
import ar.edu.unq.epersgeist.persistencia.UbicacionMongo;

import java.util.List;

public record SnapshotMongo(List<UbicacionMongo> ubicaciones, List<PosicionDTO> posicionesEspiritus, List<PosicionDTO> posicionesMediums) {
}
