package ar.edu.unq.epersgeist.exception;

public class DominarRecursivoException extends RuntimeException {
    public DominarRecursivoException() {
        super("El espiritu no puede dominar a su dominante porque se convierte en un dominante dominado");
    }
}
