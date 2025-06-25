package ar.edu.unq.epersgeist.controller.dto.ubicacion;

import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record CoordenadaDTO(
    @NotNull(message = "La latitud no puede ser null")
    @DecimalMin(value = "-90.0") @DecimalMax(value = "90.0")
    Double latitud,

    @NotNull(message = "La longitud no puede ser null")
    @DecimalMin(value = "-180.0") @DecimalMax(value = "180.0")
    Double longitud
) {

    public Coordenada aModelo() {
        return new Coordenada(this.latitud, this.longitud);
    }

    public static CoordenadaDTO desdeModelo(Coordenada coordenada) {
        return new CoordenadaDTO(coordenada.latitud(), coordenada.longitud());
    }

    public static CoordenadaDTO desdePuntos(Double lat, Double lng) {
        return new CoordenadaDTO(lat, lng);
    }
}