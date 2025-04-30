package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Espiritu;

public record EspirituBodyUpdateDTO(String nombre) {

    public Espiritu aModelo(Espiritu espiritu) {
        espiritu.setNombre(this.nombre);
        return espiritu;
    }
}
