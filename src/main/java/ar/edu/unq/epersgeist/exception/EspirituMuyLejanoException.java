package ar.edu.unq.epersgeist.exception;

public class EspirituMuyLejanoException extends RuntimeException {
    public EspirituMuyLejanoException(String nombreEspirituInvocado, String nombreMediumInvocador) {
        super("El espíritu " + nombreEspirituInvocado + " está muy muy lejano de " + nombreMediumInvocador);
    }
}