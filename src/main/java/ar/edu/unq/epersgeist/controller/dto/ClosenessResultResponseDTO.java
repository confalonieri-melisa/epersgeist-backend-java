package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.controller.dto.ubicacion.UbicacionResponseDTO;
import ar.edu.unq.epersgeist.modelo.estadistica.ClosenessResult;

public record ClosenessResultResponseDTO(UbicacionResponseDTO ubicacion, Double closeness) {
    public static ClosenessResultResponseDTO desdeModelo(ClosenessResult closenessResult) {
        return new ClosenessResultResponseDTO(
                UbicacionResponseDTO.desdeModelo(closenessResult.ubicacion()),
                closenessResult.closeness()
        );
    }
}