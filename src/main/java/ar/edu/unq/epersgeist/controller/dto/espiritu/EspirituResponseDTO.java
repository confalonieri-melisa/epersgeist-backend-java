package ar.edu.unq.epersgeist.controller.dto.espiritu;

import ar.edu.unq.epersgeist.controller.dto.ubicacion.CoordenadaDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.SimpleUbicacionResponseDTO;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

public record EspirituResponseDTO(Long id, String nombre, Integer nivelDeConexion, String tipo, SimpleUbicacionResponseDTO ubicacion,
                                  CoordenadaDTO coordenada, Long mediumId, Long dominanteId) {

    public static EspirituResponseDTO desdeModelo(Espiritu espiritu) {
        return new EspirituResponseDTO(
                espiritu.getId(),
                espiritu.getNombre(),
                espiritu.getNivelDeConexion(),
                espiritu.getClass().getSimpleName(),
                SimpleUbicacionResponseDTO.desdeModelo(espiritu.getUbicacion()),
                CoordenadaDTO.desdeModelo(espiritu.getCoordenada()),
                espiritu.getMedium() != null ? espiritu.getMedium().getId() : null,
                espiritu.getDominante() != null ? espiritu.getDominante().getId() : null
        );
    }

}