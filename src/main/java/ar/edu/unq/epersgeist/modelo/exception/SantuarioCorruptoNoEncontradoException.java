package ar.edu.unq.epersgeist.modelo.exception;

public class SantuarioCorruptoNoEncontradoException extends RuntimeException {
    public SantuarioCorruptoNoEncontradoException() {
        super("No se puede encontrar el santuario mas corrupto");
    }
}
