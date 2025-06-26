package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.persistencia.dto.EspirituRavenDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class RealidadParalela {
    private String id;
    private String nombre;
    private List<Evento>  eventos;
    private List<EspirituRavenDTO> espiritus;

    public RealidadParalela(String nombre, Evento trigger, List<EspirituRavenDTO> espiritus) {
        this.nombre = nombre;
        this.eventos = List.of(trigger);
        this.espiritus = espiritus;
    }
}