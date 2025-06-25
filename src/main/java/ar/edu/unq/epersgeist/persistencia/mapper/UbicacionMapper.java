package ar.edu.unq.epersgeist.persistencia.mapper;

import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.UbicacionMongo;
import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import org.springframework.stereotype.Component;

@Getter @Setter @NoArgsConstructor

@Component
public class UbicacionMapper {

    public UbicacionNeo toNeo(Ubicacion ubicacion, Long idSQL) {
        return UbicacionNeo.builder()
                .idSQL(idSQL)
                .nombre(ubicacion.getNombre())
                .flujoDeEnergia(ubicacion.getFlujoDeEnergia())
                .build();
    }

    public UbicacionMongo toMongo(Ubicacion ubicacion, Long idSQL, GeoJsonPolygon coordenadas) {
        return UbicacionMongo.builder()
                .idSQL(idSQL)
                .nombre(ubicacion.getNombre())
                .coordenadas(coordenadas)
                .build();
    }
}