package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Evento {
    private String id;
    private String tipo;
    private Long dominanteId;
    private Long dominadoId;

    public static Evento crearTrigger(Espiritu dominante, Long dominadoId) {
        var tipo = TipoEvento.quienSoyTrigger(dominante);
        return crear(tipo, dominante.getId(), dominadoId);
    }

    private static Evento crear(String tipo, Long dominanteId, Long dominadoId) {
        return Evento.builder().tipo(tipo).dominanteId(dominanteId).dominadoId(dominadoId).build();
    }
}