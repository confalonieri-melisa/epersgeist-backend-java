package ar.edu.unq.epersgeist.modelo.exception;

public class TipoEspirituInvalidoException extends RuntimeException {
    public TipoEspirituInvalidoException() {
        super("El tipo de Espiritu no es valido");
    }
}
