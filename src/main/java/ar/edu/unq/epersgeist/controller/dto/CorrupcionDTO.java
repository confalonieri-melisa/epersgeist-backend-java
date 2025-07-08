package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Corrupcion;

public record CorrupcionDTO(int corrupcionActual, int demoniosDominantes, int angelesDominantes) {

    public static CorrupcionDTO desdeModelo(Corrupcion corrupcion) {
        return new CorrupcionDTO(
                corrupcion.getCorrupcionFinal(),
                corrupcion.getDemoniosDominantes(),
                corrupcion.getAngelesDominantes()
        );
    }
}
