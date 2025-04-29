package ar.edu.unq.epersgeist.modelo.exception;

public class EspirituIncompatibleConUbicacion extends RuntimeException {
    public EspirituIncompatibleConUbicacion() {
        super("El espiritu seleccionado no puede invoacarse en este tipo de ubicacion.");
    }
}
