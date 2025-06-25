package ar.edu.unq.epersgeist.controller.dto.medium;

import ar.edu.unq.epersgeist.controller.dto.ubicacion.CoordenadaDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.SimpleUbicacionResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.espiritu.SimpleEspirituResponseDTO;
import ar.edu.unq.epersgeist.modelo.medium.Medium;

import java.util.List;
import java.util.stream.Collectors;

public record MediumResponseDTO(Long id, String nombre, Integer manaMax, Integer mana, SimpleUbicacionResponseDTO ubicacion,
                                CoordenadaDTO coordenada, List<SimpleEspirituResponseDTO> espiritus) {

    public static MediumResponseDTO desdeModelo(Medium medium) {
        return new MediumResponseDTO(
                medium.getId(),
                medium.getNombre(),
                medium.getManaMax(),
                medium.getMana(),
                SimpleUbicacionResponseDTO.desdeModelo(medium.getUbicacion()),
                CoordenadaDTO.desdeModelo(medium.getCoordenada()),
                medium.getEspiritus().stream().map(SimpleEspirituResponseDTO::desdeModelo).collect(Collectors.toList())
        );
    }
}