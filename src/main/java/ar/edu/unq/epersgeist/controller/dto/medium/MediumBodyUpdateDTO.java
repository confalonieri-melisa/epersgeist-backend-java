package ar.edu.unq.epersgeist.controller.dto.medium;

import ar.edu.unq.epersgeist.modelo.medium.Medium;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MediumBodyUpdateDTO(
        @NotBlank(message = "El nombre no puede ser vacio") String nombre,
        @NotNull(message = "El manaMax no puede ser null") Integer manaMax) {

    public Medium aModelo(Medium medium) {
        medium.setNombre(this.nombre);
        medium.setManaMax(this.manaMax);
        return medium;
    }
}