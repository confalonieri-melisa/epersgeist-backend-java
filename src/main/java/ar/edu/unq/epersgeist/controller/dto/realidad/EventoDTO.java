package ar.edu.unq.epersgeist.controller.dto.realidad;

import ar.edu.unq.epersgeist.modelo.Evento;

public record EventoDTO(String id, String tipo, Long dominanteId, String nombreDominante, Long dominadoId, String nombreDominado) {

    public static EventoDTO desdeModelo(Evento evento) {
        return new EventoDTO(
                evento.getId(),
                evento.getTipo(),
                evento.getDominanteId(),
                evento.getNombreDominante(),
                evento.getDominadoId(),
                evento.getNombreDominado()
        );
    }
}
