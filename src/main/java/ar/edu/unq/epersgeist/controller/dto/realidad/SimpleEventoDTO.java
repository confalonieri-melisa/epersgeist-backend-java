package ar.edu.unq.epersgeist.controller.dto.realidad;

import ar.edu.unq.epersgeist.modelo.Evento;

public record SimpleEventoDTO(String id, String tipo, String nombreDominante, String nombreDominado) {

    public static SimpleEventoDTO desdeModelo(Evento evento) {
        return new SimpleEventoDTO(
                evento.getId(),
                evento.getTipo(),
                evento.getNombreDominante(),
                evento.getNombreDominado()
        );
    }
}
