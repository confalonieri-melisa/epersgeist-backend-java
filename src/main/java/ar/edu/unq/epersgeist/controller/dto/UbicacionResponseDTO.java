package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Ubicacion;

public record UbicacionResponseDTO(Long id, String nombre, Integer flujoDeEnergia, String tipo) {

    public static UbicacionResponseDTO desdeModelo(Ubicacion ubicacion) {
        return new UbicacionResponseDTO(
                ubicacion.getId(),
                ubicacion.getNombre(),
                ubicacion.getFlujoDeEnergia(),
                ubicacion.getClass().getSimpleName()
        );
    }

}
