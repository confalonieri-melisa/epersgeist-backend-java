package ar.edu.unq.epersgeist.exception;

public class UbicacionInalcanzableException extends RuntimeException {
    public UbicacionInalcanzableException() {
        super("La ubicacion esta muy lejos o no existe");
    }
}
