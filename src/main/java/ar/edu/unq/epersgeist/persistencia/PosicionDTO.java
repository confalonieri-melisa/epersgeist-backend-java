package ar.edu.unq.epersgeist.persistencia;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter @Setter @NoArgsConstructor

@Document("Posiciones")
public class PosicionDTO {
    @Id
    private String id;
    private Long idSQL;
    private String entidad;
    private GeoJsonPoint coordenada;
}
