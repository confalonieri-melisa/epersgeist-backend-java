package ar.edu.unq.epersgeist.modelo;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "Evento"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = EventoConectar.class, name = "Conectar"),
        @JsonSubTypes.Type(value = EventoExorcizar.class, name = "Exorcizar")
})

public abstract class Evento {
    private String id;
    private TipoEvento tipo;

    public Evento(TipoEvento tipo) {
        this.tipo = tipo;
    }
}
