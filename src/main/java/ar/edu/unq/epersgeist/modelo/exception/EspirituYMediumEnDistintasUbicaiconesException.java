package ar.edu.unq.epersgeist.modelo.exception;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

public class EspirituYMediumEnDistintasUbicaiconesException extends RuntimeException {
    public EspirituYMediumEnDistintasUbicaiconesException(Espiritu espiritu, Ubicacion ubicacionMedium) {
        super("El espíritu [" + espiritu.getNombre() + "] no se encuentra en [" + ubicacionMedium.getNombre() + "], se encuentra en [" + espiritu.getUbicacion().getNombre() + "]");
    }
}
