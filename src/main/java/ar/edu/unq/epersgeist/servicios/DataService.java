package ar.edu.unq.epersgeist.servicios;

public interface DataService {
    void crear100Ubicaciones();
    void conectar100ubicacionesA10UbicacionesAleatorias();
    void conectarHardcodeadoA10Ubicaciones(Long idOrigen);
}
