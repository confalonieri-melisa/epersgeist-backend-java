package ar.edu.unq.epersgeist.exception;

public class EventoNoEncontradoException extends RuntimeException {
    public EventoNoEncontradoException(String eventoId) {
        super("Evento con ID '" + eventoId + "' no encontrada");
    }
}
