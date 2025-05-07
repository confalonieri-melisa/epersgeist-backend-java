package ar.edu.unq.epersgeist.modelo.exception;

public class EspirituIncompatibleConUbicacionException extends RuntimeException {
    public EspirituIncompatibleConUbicacionException() {
        super("El espiritu seleccionado no puede invocarse en este tipo de ubicacion.");
    }
}
