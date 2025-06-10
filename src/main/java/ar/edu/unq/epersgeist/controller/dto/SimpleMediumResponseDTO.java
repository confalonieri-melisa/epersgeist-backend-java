package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Medium;

import java.util.List;
import java.util.stream.Collectors;

public record SimpleMediumResponseDTO(Long id, String nombre, Integer manaMax, Integer mana, UbicacionResponseDTO ubicacion, List<EspirituResponseDTO> espiritus) {

    public static SimpleMediumResponseDTO desdeModelo(Medium medium) {
        return new SimpleMediumResponseDTO(
                medium.getId(),
                medium.getNombre(),
                medium.getManaMax(),
                medium.getMana(),
                UbicacionResponseDTO.desdeModelo(medium.getUbicacion()),
                medium.getEspiritus().stream().map(EspirituResponseDTO::desdeModelo).collect(Collectors.toList())
        );
    }
}