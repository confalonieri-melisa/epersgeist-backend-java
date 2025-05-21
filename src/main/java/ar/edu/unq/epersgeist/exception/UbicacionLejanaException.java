package ar.edu.unq.epersgeist.exception;

public class UbicacionLejanaException extends RuntimeException {
    public UbicacionLejanaException(String ubiOrigen, String ubiDestino) {
        super("La ubicacion " + ubiDestino + " esta muy muy lejana de " + ubiOrigen);
    }
}

