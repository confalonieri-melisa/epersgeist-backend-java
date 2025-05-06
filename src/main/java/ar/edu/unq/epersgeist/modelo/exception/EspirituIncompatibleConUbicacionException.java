package ar.edu.unq.epersgeist.modelo.exception;

public class EspirituIncompatibleConUbicacionException extends RuntimeException {
    public EspirituIncompatibleConUbicacionException() {
        super("El espiritu seleccionado no puede invoacarse en este tipo de ubicacion.");
    }
}
