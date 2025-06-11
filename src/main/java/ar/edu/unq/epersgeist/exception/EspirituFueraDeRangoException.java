package ar.edu.unq.epersgeist.exception;

public class EspirituFueraDeRangoException extends RuntimeException {
    public EspirituFueraDeRangoException() {
        super("Por favor respeta los rangos de los espiritus a dominar");
    }
}
