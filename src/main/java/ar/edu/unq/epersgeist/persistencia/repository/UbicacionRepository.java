package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.Ubicacion;
import org.springframework.data.util.Pair;

import java.util.List;
import java.util.Optional;

public interface UbicacionRepository {
    Ubicacion crear(Ubicacion ubicacion);
    Optional<Ubicacion> recuperar(Long ubicacionId);
    List<Ubicacion> recuperarTodos();
    void actualizar (Ubicacion ubicacion);
    void eliminar(Ubicacion ubicacion);
    void verificarSiExisteUbicacion(Long id);
    void verificarNombreValido(String nombre);
    void conectar(Long idOrigen, Long idDestino);
    boolean estanConectadas(Long idOrigen, Long idDestino);
    List<Ubicacion> ubicacionesSobrecargadas(int umbralDeEnergia);
    List<Ubicacion> caminoMasCorto(Long idOrigen, Long idDestino);
    List<Pair<Ubicacion, Double>> closenessOf(List<Long> ids);
    void verificarSiExistenUbicaciones(List<Long> ids);
}
