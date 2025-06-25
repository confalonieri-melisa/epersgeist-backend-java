package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter @NoArgsConstructor

public class RealidadParalela {
    private String id;
    private String nombre;
    private List<Evento>  eventos;
    private List<Espiritu> espiritus;

    public RealidadParalela(String nombre, Evento trigger, List<Espiritu> espiritus) {
        this.nombre = nombre;
        this.eventos = List.of(trigger);
        this.espiritus = espiritus;
    }
}
