package ar.edu.unq.epersgeist.persistencia.repository;

import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

public interface PosicionRepository {
    void guardar(Long idSQL, String entidad, GeoJsonPoint coordenada);
    void eliminar(Long idSQL, String entidad);
}
