package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.persistencia.dto.EspirituRavenDTO;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class RealidadParalela {
    private String id;
    private String nombre;
    private List<Evento> eventos = new ArrayList<>();
    private List<EspirituRavenDTO> espiritus;

    public RealidadParalela(Evento trigger, List<EspirituRavenDTO> espiritus) {
        this.nombre = this.generarNombre(trigger);
        this.agregarEvento(trigger);
        this.espiritus = espiritus;
    }

    public void agregarEvento(Evento evento) {
        this.eventos.add(evento);
    }

    private String generarNombre(Evento trigger) {
        return "Realidad creada a partir de " + trigger.getTipo() + " " + trigger.getId();
    }

    public Evento eventoTrigger() {
        return eventos.getFirst();
    }
}