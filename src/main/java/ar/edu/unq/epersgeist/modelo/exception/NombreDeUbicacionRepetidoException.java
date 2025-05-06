package ar.edu.unq.epersgeist.modelo.exception;

final public class NombreDeUbicacionRepetidoException extends RuntimeException {

    public NombreDeUbicacionRepetidoException(String nombre) {
        super("El nombre de ubicacion [" + nombre + "] ya está siendo utilizado y no puede volver a crearse");
    }
}
