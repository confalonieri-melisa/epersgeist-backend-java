package ar.edu.unq.epersgeist.modelo.exception;

public class ExorcistaSinAngelesException extends RuntimeException {
    public ExorcistaSinAngelesException() {
        super("El exorcista debe tener al menos un angel conectado para realizar el exorcismo");
    }
}
