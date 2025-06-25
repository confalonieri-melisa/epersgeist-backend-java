package ar.edu.unq.epersgeist.controller.dto.ubicacion;

import ar.edu.unq.epersgeist.persistencia.dto.PosicionDTO;

public record PosicionResponseDTO(Long idSQL, String entidad, CoordenadaDTO coordenada) {

    public static PosicionResponseDTO desdeModelo(PosicionDTO posicion) {
        return new PosicionResponseDTO(
                posicion.getIdSQL(),
                posicion.getEntidad().toString(),
                CoordenadaDTO.desdePuntos(posicion.getCoordenada().getY(), posicion.getCoordenada().getX())
        );
    }
}
