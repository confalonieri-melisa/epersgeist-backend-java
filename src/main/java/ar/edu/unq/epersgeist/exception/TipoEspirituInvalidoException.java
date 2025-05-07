package ar.edu.unq.epersgeist.exception;

public class TipoEspirituInvalidoException extends RuntimeException {
    public TipoEspirituInvalidoException() {
        super("El tipo de Espiritu no es valido");
    }
}
