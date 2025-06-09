package ar.edu.unq.epersgeist.persistencia.mapper;

import ar.edu.unq.epersgeist.controller.dto.AreaDTO;
import ar.edu.unq.epersgeist.controller.dto.CoordenadaDTO;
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

    public GeoJsonPoint toPoint(CoordenadaDTO coordenadaDTO) {
        Double lng = coordenadaDTO.longitud();
        Double lat = coordenadaDTO.latitud();
        return new GeoJsonPoint(lng, lat);
    }

    public GeoJsonPolygon toPolygon(AreaDTO areaDTO) {
        List<CoordenadaDTO> coordenadas = areaDTO.vertices();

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
}
