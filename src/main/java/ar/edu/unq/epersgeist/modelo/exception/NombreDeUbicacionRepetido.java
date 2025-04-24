package ar.edu.unq.epersgeist.modelo.exception;

final public class NombreDeUbicacionRepetido extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public NombreDeUbicacionRepetido(String nombre) {
        super("El nombre de ubicacion [" + nombre + "] ya está siendo utilizado y no puede volver a crearse");
    }
}
