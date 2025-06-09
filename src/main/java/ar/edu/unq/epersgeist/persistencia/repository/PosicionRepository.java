package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.Coordenada;
import ar.edu.unq.epersgeist.modelo.Entidad;
import ar.edu.unq.epersgeist.persistencia.PosicionDTO;

import java.util.Optional;

public interface PosicionRepository {
    void guardar(Long idSQL, Entidad entidad, Coordenada coordenada);
    void eliminar(Long idSQL, Entidad entidad);
    Optional<PosicionDTO> recuperar(Long idSQL, Entidad entidad);
}
