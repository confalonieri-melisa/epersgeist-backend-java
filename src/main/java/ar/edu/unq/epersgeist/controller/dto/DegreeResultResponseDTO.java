package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.DegreeResult;

public record DegreeResultResponseDTO(UbicacionResponseDTO ubicacion, Double degree) {
    public static DegreeResultResponseDTO desdeModelo(DegreeResult degreeResult) {
        return new DegreeResultResponseDTO(
                UbicacionResponseDTO.desdeModelo(degreeResult.ubicacion()),
                degreeResult.degree()
        );
    }
}

