package ar.edu.unq.epersgeist.modelo.exception;

public class ConexionInvalidaException extends RuntimeException {

  public ConexionInvalidaException() {
    super("El nivel de conexion seleccionado es invalido");
  }
}
