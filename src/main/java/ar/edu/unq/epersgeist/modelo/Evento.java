package ar.edu.unq.epersgeist.modelo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

public abstract class Evento {
    private String id;
    private TipoEvento tipo;

    public Evento(TipoEvento tipo) {
        this.tipo = tipo;
    }
}
