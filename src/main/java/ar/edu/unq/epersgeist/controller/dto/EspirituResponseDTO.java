package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Espiritu;

public record EspirituResponseDTO(Long id, String nombre, Integer nivelDeConexion, String tipo, UbicacionResponseDTO ubicacion, Long mediumId) {

    public static EspirituResponseDTO desdeModelo(Espiritu espiritu) {
        return new EspirituResponseDTO(
                espiritu.getId(),
                espiritu.getNombre(),
                espiritu.getNivelDeConexion(),
                espiritu.getClass().getSimpleName(),
                UbicacionResponseDTO.desdeModelo(espiritu.getUbicacion()),
                espiritu.getMedium() != null ? espiritu.getMedium().getId() : null
        );
    }

}

