package ar.edu.unq.epersgeist.modelo.exception;

import ar.edu.unq.epersgeist.modelo.Espiritu;

public class EspirituNoLibreException extends RuntimeException {
  public EspirituNoLibreException(Espiritu espiritu) {
    super("El espíritu [" + espiritu.getNombre() + "] no se encuentra libre en este momento, puede dejar su mensaje despues de la señal BEEEEP");
  }
}
