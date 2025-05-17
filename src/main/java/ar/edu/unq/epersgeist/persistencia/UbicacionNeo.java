package ar.edu.unq.epersgeist.persistencia;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.List;

@Getter @Setter @NoArgsConstructor

@Node("Ubicacion")
public class UbicacionNeo {
    @Id
    private Long idSQL;

    private String nombre;

    private Integer flujoDeEnergia;

    @Relationship(type = "CONECTADA_A")
    private List<UbicacionNeo> conexiones;

    public UbicacionNeo(Long idSQL, String nombre, Integer flujoDeEnergia) {
        this.idSQL = idSQL;
        this.nombre = nombre;
        this.flujoDeEnergia = flujoDeEnergia;
    }
}
