package ar.edu.unq.epersgeist.persistencia;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter @Setter @NoArgsConstructor

@Document("Ubicaciones")
public class UbicacionMongo {
    @Id
    private String id;
    private Long idSQL;
    private String nombre;
    private GeoJsonPolygon area;
}
