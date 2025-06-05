package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.*;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;

import java.util.List;
import java.util.Optional;

public interface UbicacionService {
    Ubicacion crear(Ubicacion ubicacion, GeoJsonPolygon area);
    Optional<Ubicacion> recuperar(Long ubicacionId);
    List<Ubicacion> recuperarTodos();
    void actualizar (Ubicacion ubicacion);
    void eliminar(Ubicacion ubicacion);
    List<Medium> mediumsSinEspiritusEn(Long ubicacionId);
    List<Espiritu> espiritusEn(Long ubicacionId);
    void conectar(Long idOrigen, Long idDestino);
    boolean estanConectadas(Long idOrigen, Long idDestino);
    List<Ubicacion> ubicacionesSobrecargadas(int umbralDeEnergia);
    List<Ubicacion> caminoMasCorto(Long idOrigen, Long idDestino);
    List<ClosenessResult> closenessOf(List<Long> ids);
    List<DegreeResult> degreeOf(List<Long> ids);
}
