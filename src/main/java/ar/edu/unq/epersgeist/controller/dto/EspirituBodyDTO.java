package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EspirituBodyDTO(
        @NotBlank(message = "El nombre no puede ser vacio") String nombre,
        @NotNull(message = "El ID de ubicacion no puede ser null") Long ubicacionID,
        @NotNull(message = "La coordenada no puede ser null") CoordenadaDTO coordenadaDTO,
        @NotBlank(message = "El tipo no puede ser vacio") String tipo) {

    public Espiritu aModelo(Ubicacion ubicacion) {
        TipoEspiritu tipoEnum = TipoEspiritu.desdeString(this.tipo);
        return tipoEnum.crear(this.nombre, ubicacion, coordenadaDTO.aModelo());
    }
}