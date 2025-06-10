package ar.edu.unq.epersgeist.exception;

public class CoordenadasInsuficientesException extends RuntimeException {
    public CoordenadasInsuficientesException() {
        super("No hay coordenadas suficientes para formar un área");
    }
}
