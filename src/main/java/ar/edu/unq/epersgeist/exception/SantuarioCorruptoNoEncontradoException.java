package ar.edu.unq.epersgeist.exception;

public class SantuarioCorruptoNoEncontradoException extends RuntimeException {
    public SantuarioCorruptoNoEncontradoException() {
        super("No se puede encontrar el santuario mas corrupto");
    }
}
