package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Ubicacion;

import java.util.List;
import java.util.stream.Collectors;

public record UbicacionResponseDTO(Long id, String nombre, Integer flujoDeEnergia, String tipo, List<CoordenadaDTO> coordenadas) {

    public static UbicacionResponseDTO desdeModelo(Ubicacion ubicacion) {
        return new UbicacionResponseDTO(
                ubicacion.getId(),
                ubicacion.getNombre(),
                ubicacion.getFlujoDeEnergia(),
                ubicacion.getClass().getSimpleName(),
                ubicacion.getCoordenadas().stream().map(CoordenadaDTO::desdeModelo).collect(Collectors.toList())
        );
    }

}
