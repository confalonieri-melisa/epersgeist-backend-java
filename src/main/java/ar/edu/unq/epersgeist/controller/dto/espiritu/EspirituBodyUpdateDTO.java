package ar.edu.unq.epersgeist.controller.dto.espiritu;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import jakarta.validation.constraints.NotBlank;

public record EspirituBodyUpdateDTO(@NotBlank(message = "El nombre no puede ser vacio") String nombre) {

    public Espiritu aModelo(Espiritu espiritu) {
        espiritu.setNombre(this.nombre);
        return espiritu;
    }
}