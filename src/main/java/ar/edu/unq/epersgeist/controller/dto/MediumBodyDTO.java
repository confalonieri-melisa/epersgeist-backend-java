package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

public record MediumBodyDTO(String nombre, int mana, int manaMax, Long ubicacionID) {

    public Medium aModelo(Ubicacion ubicacion) {
        return new Medium(this.nombre, this.manaMax, this.mana, ubicacion);
    }
}
