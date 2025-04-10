package ar.edu.unq.epersgeist.modelo.exception;

public class PaginacionInvalidaException extends RuntimeException {
    public PaginacionInvalidaException() {
        super("El número ingresado es menor a 0");
    }
}
