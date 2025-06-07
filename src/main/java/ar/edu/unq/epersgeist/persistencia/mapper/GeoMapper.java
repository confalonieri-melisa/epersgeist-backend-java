package ar.edu.unq.epersgeist.persistencia.mapper;

import ar.edu.unq.epersgeist.exception.CoordenadasInsuficientesException;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Getter @Setter @NoArgsConstructor

@Component
public class GeoMapper {

    public GeoJsonPoint toPoint(Double lng, Double lat) {
        return new GeoJsonPoint(lng, lat);
    }

    public GeoJsonPolygon toPolygon(List<List<Double>> coordenadas) {
        if(coordenadas.size() < 3) {
            throw new CoordenadasInsuficientesException();
        }

        List<Point> vertices = coordenadas.stream()
                .map(coord -> new Point(coord.get(0), coord.get(1)))
                .collect(Collectors.toList());

        var primero = vertices.getFirst();
        var ultimo = vertices.getLast();

        if(!primero.equals(ultimo)) {
            vertices.add(primero);
        }

        return new GeoJsonPolygon(vertices);
    }
}
