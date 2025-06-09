package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Medium;

import java.util.List;
import java.util.stream.Collectors;

public record MediumResponseDTO(Long id, String nombre, Integer manaMax, Integer mana, UbicacionResponseDTO ubicacion,
                                CoordenadaDTO coordenadaDTO, List<EspirituResponseDTO> espiritus) {

    public static MediumResponseDTO desdeModelo(Medium medium) {
        return new MediumResponseDTO(
                medium.getId(),
                medium.getNombre(),
                medium.getManaMax(),
                medium.getMana(),
                UbicacionResponseDTO.desdeModelo(medium.getUbicacion()),
                CoordenadaDTO.desdeModelo(medium.getCoordenada()),
                medium.getEspiritus().stream().map(EspirituResponseDTO::desdeModelo).collect(Collectors.toList())
        );
    }
}
