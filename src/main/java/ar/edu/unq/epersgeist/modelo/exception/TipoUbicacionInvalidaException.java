package ar.edu.unq.epersgeist.modelo.exception;

public class TipoUbicacionInvalidaException extends RuntimeException {
    public TipoUbicacionInvalidaException() {
        super("El tipo de Ubicacion no es valido");
    }
}
