package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.ClosenessResult;
import ar.edu.unq.epersgeist.modelo.DegreeResult;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;

import java.util.List;
import java.util.Optional;

public interface UbicacionRepository {
    Ubicacion crear(Ubicacion ubicacion, GeoJsonPolygon area);
    Optional<Ubicacion> recuperar(Long ubicacionId);
    List<Ubicacion> recuperarTodos();
    void actualizar (Ubicacion ubicacion);
    void eliminar(Ubicacion ubicacion);
    void verificarSiExisteUbicacion(Long id);
    void verificarSiExistenUbicaciones(List<Long> ids);
    void verificarNombreValido(String nombre);
    void conectar(Long idOrigen, Long idDestino);
    boolean estanConectadas(Long idOrigen, Long idDestino);
    List<Ubicacion> ubicacionesSobrecargadas(int umbralDeEnergia);
    List<Ubicacion> caminoMasCorto(Long idOrigen, Long idDestino);
    List<ClosenessResult> closenessOf(List<Long> ids);
    List<DegreeResult> degreeOf(List<Long> ids);
    void verificarCoordenadaEnUbicacion(GeoJsonPoint coordenada, Ubicacion ubicacion);
}
