package ar.edu.unq.epersgeist.controller.dto.ubicacion;

import ar.edu.unq.epersgeist.persistencia.UbicacionMongo;

import java.util.List;
import java.util.stream.Collectors;

public record UbicacionMongoDTO(Long idSQL, String nombre, List<CoordenadaDTO> coordenadas) {

    public static UbicacionMongoDTO desdeModelo(UbicacionMongo ubicacion) {
        return new UbicacionMongoDTO(
                ubicacion.getIdSQL(),
                ubicacion.getNombre(),
                ubicacion.getCoordenadas().getPoints().stream()
                        .map(point -> CoordenadaDTO.desdePuntos(point.getX(), point.getY()))
                        .collect(Collectors.toList()));
    }
}
