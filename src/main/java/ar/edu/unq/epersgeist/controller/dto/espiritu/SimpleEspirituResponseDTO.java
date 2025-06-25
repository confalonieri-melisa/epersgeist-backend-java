package ar.edu.unq.epersgeist.controller.dto.espiritu;

import ar.edu.unq.epersgeist.controller.dto.ubicacion.SimpleUbicacionResponseDTO;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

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