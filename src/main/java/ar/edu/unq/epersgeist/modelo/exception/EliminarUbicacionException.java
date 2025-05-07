package ar.edu.unq.epersgeist.modelo.exception;

public class EliminarUbicacionException extends RuntimeException {
    public EliminarUbicacionException() {
        super("No se puede eliminar la ubicacion ya que posee espiritus y/o mediums.");
    }
}
