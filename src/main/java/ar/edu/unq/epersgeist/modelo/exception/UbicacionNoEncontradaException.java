package ar.edu.unq.epersgeist.modelo.exception;

public class UbicacionNoEncontradaException extends RuntimeException {
    public UbicacionNoEncontradaException() {
        super("Ubicacion no encontrada");
    }
}
