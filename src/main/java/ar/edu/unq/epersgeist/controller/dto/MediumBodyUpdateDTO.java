package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Medium;

public record MediumBodyUpdateDTO(String nombre, int manaMax) {

    public Medium aModelo(Medium medium) {
        medium.setNombre(this.nombre);
        medium.setManaMax(this.manaMax);
        return medium;
    }
}
