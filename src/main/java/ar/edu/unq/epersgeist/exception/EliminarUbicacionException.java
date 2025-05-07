package ar.edu.unq.epersgeist.exception;

public class EliminarUbicacionException extends RuntimeException {
    public EliminarUbicacionException(String message) {
        super("No puede eliminarse la ubicacion porque hay al menos un " + message);

    }
}
