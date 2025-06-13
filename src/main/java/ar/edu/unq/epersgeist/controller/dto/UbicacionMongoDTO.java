package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.persistencia.UbicacionMongo;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;

public record UbicacionMongoDTO(Long idSQL, String nombre, GeoJsonPolygon coordenadas) {

    public static UbicacionMongoDTO desdeModelo(UbicacionMongo ubicacion) {
        return new UbicacionMongoDTO(
                ubicacion.getIdSQL(),
                ubicacion.getNombre(),
                ubicacion.getCoordenadas());
    }
}
