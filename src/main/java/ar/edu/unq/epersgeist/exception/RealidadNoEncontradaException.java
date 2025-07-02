package ar.edu.unq.epersgeist.exception;

public class RealidadNoEncontradaException extends RuntimeException {
    public RealidadNoEncontradaException(String realidadId) {
        super("Realidad paralela con ID '" + realidadId + "' no encontrada");
    }
}
