package ar.edu.unq.epersgeist.exception;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;

public class EspirituYMediumEnDistintasUbicacionesException extends RuntimeException {
    public EspirituYMediumEnDistintasUbicacionesException(Espiritu espiritu, Ubicacion ubicacionMedium) {
        super("El espíritu [" + espiritu.getNombre() + "] no se encuentra en [" + ubicacionMedium.getNombre() + "], se encuentra en [" + espiritu.getUbicacion().getNombre() + "]");
    }
}