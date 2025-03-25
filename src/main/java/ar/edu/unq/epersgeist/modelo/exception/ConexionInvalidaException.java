package ar.edu.unq.epersgeist.modelo.exception;

import ar.edu.unq.epersgeist.modelo.Espiritu;

public class ConexionInvalidaException extends RuntimeException {

  public ConexionInvalidaException() {
    super("El nivel de conexion seleccionado es invalido");
  }
}
