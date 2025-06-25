package ar.edu.unq.epersgeist.controller.dto.medium;

import ar.edu.unq.epersgeist.controller.dto.ubicacion.CoordenadaDTO;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MediumBodyDTO(
        @NotBlank(message = "El nombre no puede ser vacio") String nombre,
        @NotNull(message = "El manaMax no puede ser null") Integer manaMax,
        @NotNull(message = "El mana no puede ser null") Integer mana,
        @NotNull(message = "El ID de ubicacion no puede ser null") Long ubicacionID,
        @NotNull (message = "La coordenada no puede ser null") CoordenadaDTO coordenada) {

    public Medium aModelo(Ubicacion ubicacion) {
        return new Medium(this.nombre, this.manaMax, this.mana, ubicacion, this.coordenada.aModelo());
    }
}