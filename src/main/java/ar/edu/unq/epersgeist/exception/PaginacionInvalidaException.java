package ar.edu.unq.epersgeist.exception;

public class PaginacionInvalidaException extends RuntimeException {
    public PaginacionInvalidaException() {
        super("La pagina seleccionada o la cantidad de elementos por página es invalido.");
    }
}
