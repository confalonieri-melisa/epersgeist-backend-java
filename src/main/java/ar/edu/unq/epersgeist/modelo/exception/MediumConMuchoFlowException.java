package ar.edu.unq.epersgeist.modelo.exception;

public class MediumConMuchoFlowException extends RuntimeException {
    public MediumConMuchoFlowException() {
        super("El medium tiene mucho mana y no puede conectarse a este espiritu B)");
    }
}
