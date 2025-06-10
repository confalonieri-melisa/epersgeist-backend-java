package ar.edu.unq.epersgeist.persistencia;

import ar.edu.unq.epersgeist.modelo.Entidad;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexType;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@Builder
@Document("Posiciones")
@CompoundIndex(name = "idx_idSQL_entidad", def = "{'idSQL': 1, 'entidad': 1}", unique = true)
public class PosicionDTO {
    @Id
    private String id;

    private Long idSQL;

    private Entidad entidad;

    @GeoSpatialIndexed(type = GeoSpatialIndexType.GEO_2DSPHERE)
    private GeoJsonPoint coordenada;
}