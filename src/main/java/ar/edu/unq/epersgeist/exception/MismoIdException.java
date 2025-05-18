package ar.edu.unq.epersgeist.exception;

public class MismoIdException extends RuntimeException {
    public MismoIdException() {
        super("No se puede realizar esta operación porque los ids son iguales");
    }
}
