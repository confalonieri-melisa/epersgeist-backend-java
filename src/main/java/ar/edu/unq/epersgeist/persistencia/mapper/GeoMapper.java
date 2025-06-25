package ar.edu.unq.epersgeist.persistencia.mapper;

import ar.edu.unq.epersgeist.exception.CoordenadasInsuficientesException;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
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

    public GeoJsonPoint toPoint(Coordenada coordenada) {
        Double lng = coordenada.longitud();
        Double lat = coordenada.latitud();
        return new GeoJsonPoint(lng, lat);
    }

    public Coordenada fromPoint(GeoJsonPoint point) {
        return new Coordenada(point.getY(), point.getX());
    }

    public GeoJsonPolygon toPolygon(List<Coordenada> coordenadas) {
        if(coordenadas.size() < 3) {
            throw new CoordenadasInsuficientesException();
        }

        List<Point> vertices = coordenadas.stream()
                .map(c -> new Point(c.longitud(), c.latitud()))
                .collect(Collectors.toList());

        if(!vertices.getFirst().equals(vertices.getLast())) {
            vertices.add(vertices.getFirst());
        }

        return new GeoJsonPolygon(vertices);
    }

    public List<Coordenada> fromPolygon(GeoJsonPolygon polygon) {
        List<Coordenada> coordenadas = polygon.getPoints().stream()
                .map(point -> new Coordenada(point.getY(), point.getX()))
                .collect(Collectors.toList());
        return coordenadas;
    }
}