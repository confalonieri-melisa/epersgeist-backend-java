package ar.edu.unq.epersgeist.controller.dto;

public record CorrupcionDTO(int corrupcionActual, int demoniosDominantes, int angelesDominantes) {

    public static CorrupcionDTO desdeModelo(int corrupcion, int demoniosDominantes, int angelesDominantes) {
        return new CorrupcionDTO(
                corrupcion,
                demoniosDominantes,
                angelesDominantes
        );
    }
}
