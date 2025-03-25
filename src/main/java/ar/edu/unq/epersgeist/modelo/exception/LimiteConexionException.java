package ar.edu.unq.epersgeist.modelo.exception;


import ar.edu.unq.epersgeist.modelo.Espiritu;

public class LimiteConexionException extends RuntimeException {
    public LimiteConexionException(Espiritu espiritu) {
        super("El espíritu [" + espiritu.getNombre() + "] no puede conectarse porque alcanzó su límite de conexión");
    }
}