package ar.edu.unq.epersgeist.controller.dto.medium;

import ar.edu.unq.epersgeist.controller.dto.ubicacion.SimpleUbicacionResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.espiritu.SimpleEspirituResponseDTO;
import ar.edu.unq.epersgeist.modelo.medium.Medium;

import java.util.List;
import java.util.stream.Collectors;

public record SimpleMediumResponseDTO(Long id, String nombre, Integer manaMax, Integer mana, SimpleUbicacionResponseDTO ubicacion, List<SimpleEspirituResponseDTO> espiritus) {

    public static SimpleMediumResponseDTO desdeModelo(Medium medium) {
        return new SimpleMediumResponseDTO(
                medium.getId(),
                medium.getNombre(),
                medium.getManaMax(),
                medium.getMana(),
                SimpleUbicacionResponseDTO.desdeModelo(medium.getUbicacion()),
                medium.getEspiritus().stream().map(SimpleEspirituResponseDTO::desdeModelo).collect(Collectors.toList())
        );
    }
}