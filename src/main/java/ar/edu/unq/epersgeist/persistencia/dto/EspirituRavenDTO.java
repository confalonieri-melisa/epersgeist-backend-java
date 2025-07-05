package ar.edu.unq.epersgeist.persistencia.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@Builder
public class EspirituRavenDTO {
    private Long idSQL;
    private String tipo;
    private String nombre;
    private Long ubicacionId;
    private Long dominanteId;
    private String tipoDominante;
}