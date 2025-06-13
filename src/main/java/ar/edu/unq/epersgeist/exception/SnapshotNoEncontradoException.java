package ar.edu.unq.epersgeist.exception;

public class SnapshotNoEncontradoException extends RuntimeException {
    public SnapshotNoEncontradoException() {
        super("No hay un snapshot en la fecha buscada");
    }
}
