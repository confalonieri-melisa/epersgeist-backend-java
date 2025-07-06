package ar.edu.unq.epersgeist.exception;

public class NoExisteEstadoPrevioException extends RuntimeException {
    public NoExisteEstadoPrevioException(String realidadId) {
        super("No existe un estado previo para la realidad con ID: " + realidadId);
    }
}
