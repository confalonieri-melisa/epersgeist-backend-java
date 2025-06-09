package ar.edu.unq.epersgeist.controller.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record CoordenadaDTO(
        @NotNull(message = "La longitud no puede ser null")
        @DecimalMin(value = "-180.0") @DecimalMax(value = "180.0")
        Double longitud,

        @NotNull(message = "La latitud no puede ser null")
        @DecimalMin(value = "-90.0") @DecimalMax(value = "90.0")
        Double latitud
) {}
