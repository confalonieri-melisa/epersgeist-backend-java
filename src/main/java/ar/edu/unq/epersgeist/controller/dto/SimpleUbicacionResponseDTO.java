package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Ubicacion;

public record SimpleUbicacionResponseDTO(Long id, String nombre, Integer flujoDeEnergia, String tipo) {

    public static SimpleUbicacionResponseDTO desdeModelo(Ubicacion ubicacion) {
        return new SimpleUbicacionResponseDTO(
                ubicacion.getId(),
                ubicacion.getNombre(),
                ubicacion.getFlujoDeEnergia(),
                ubicacion.getClass().getSimpleName() );
    }

}
