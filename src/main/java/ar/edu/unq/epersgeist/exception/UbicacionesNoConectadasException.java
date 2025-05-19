package ar.edu.unq.epersgeist.exception;

public class UbicacionesNoConectadasException extends RuntimeException {
    public UbicacionesNoConectadasException() {
        super("Las ubicaciones no estan conectadas");
    }
}
