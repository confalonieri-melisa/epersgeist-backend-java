package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Coordenada;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record CoordenadaDTO(
    @NotNull(message = "La longitud no puede ser null")
    @DecimalMin(value = "-180.0") @DecimalMax(value = "180.0")
    Double longitud,

    @NotNull(message = "La latitud no puede ser null")
    @DecimalMin(value = "-90.0") @DecimalMax(value = "90.0")
    Double latitud) {

    public Coordenada aModelo() {
        return new Coordenada(this.longitud, this.latitud);
    }

    public static CoordenadaDTO desdeModelo(Coordenada coordenada) {
        return new CoordenadaDTO(coordenada.longitud(), coordenada.latitud());
    }
}
