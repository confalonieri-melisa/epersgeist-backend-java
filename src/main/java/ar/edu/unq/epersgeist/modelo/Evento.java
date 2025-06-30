package ar.edu.unq.epersgeist.modelo;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Evento {
    private String id;
    private TipoEvento tipo;
    private Long dominanteId;
    private Long dominadoId;
}