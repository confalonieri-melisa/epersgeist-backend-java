package ar.edu.unq.epersgeist.exception;

public class UmbralDeEnergiaNoPermitidoException extends RuntimeException {
    public UmbralDeEnergiaNoPermitidoException() {
        super("El umbral de energia debe estar entre 0 y 100");
    }
}
