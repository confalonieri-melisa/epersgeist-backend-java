package ar.edu.unq.epersgeist.persistencia.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

@Builder
public class EspirituRavenDTO {
    private Long idSQL;
    private String nombre;
    private Integer nivelDeConexion;
    private Long ubicacionId;
    private Long mediumId;
}