package ar.edu.unq.epersgeist.exception;

public class CoordenadaFueraDeUbicacionException extends RuntimeException {
    public CoordenadaFueraDeUbicacionException(String nombre) {
        super("La coordenada no pertenece a la ubicacion " + nombre);
    }
}
