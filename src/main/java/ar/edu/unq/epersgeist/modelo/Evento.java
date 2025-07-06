package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Evento {
    private String id;
    private String tipo;
    private Long dominanteId;
    private String nombreDominante;
    private Long dominadoId;
    private String nombreDominado;

    public static Evento crearTrigger(Espiritu dominante, Espiritu dominado) {
        var tipo = TipoEvento.quienSoyTrigger(dominante);
        return crear(tipo, dominante,  dominado);
    }

    private static Evento crear(String tipo, Espiritu dominante, Espiritu dominado) {
        return Evento.builder()
                .tipo(tipo)
                .dominanteId(dominante.getId())
                .nombreDominante(dominante.getNombre())
                .dominadoId(dominado.getId())
                .nombreDominado(dominado.getNombre())
                .build();
    }

    public static Evento crearWhatIf(Espiritu dominante, Espiritu dominado) {
        var tipo = TipoEvento.quienSoyWhatIf(dominante);
        return crear(tipo, dominante, dominado);
    }
}