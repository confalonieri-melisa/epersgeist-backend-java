package ar.edu.unq.epersgeist.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class EventoConectar extends Evento {
    private Long mediumId;
    private Long espirituId;

    public EventoConectar(TipoEvento tipo, Long mediumId, Long espirituId) {
        super(tipo);
        this.mediumId = mediumId;
        this.espirituId = espirituId;
    }
}
