package ar.edu.unq.epersgeist.modelo.exception;

public class EliminarUbicacionException extends RuntimeException {
    public EliminarUbicacionException(String message) {
        super("No puede eliminarse la ubicacion porque hay al menos un " + message);

    }
}
