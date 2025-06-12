package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Espiritu;

public record SimpleEspirituResponseDTO(Long id, String nombre, Integer nivelDeConexion, String tipo, SimpleUbicacionResponseDTO ubicacion, Long mediumId, Long dominanteId) {

    public static SimpleEspirituResponseDTO desdeModelo(Espiritu espiritu) {
        return new SimpleEspirituResponseDTO(
                espiritu.getId(),
                espiritu.getNombre(),
                espiritu.getNivelDeConexion(),
                espiritu.getClass().getSimpleName(),
                SimpleUbicacionResponseDTO.desdeModelo(espiritu.getUbicacion()),
                espiritu.getMedium() != null ? espiritu.getMedium().getId() : null,
                espiritu.getDominante() != null ? espiritu.getDominante().getId() : null
        );
    }

}

