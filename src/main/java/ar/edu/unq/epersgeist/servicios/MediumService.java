package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;

import java.util.List;
import java.util.Optional;

public interface MediumService {
    Medium crear(Medium medium);
    Optional<Medium> recuperar(Long mediumId);
    List<Medium> recuperarTodos();
    void actualizar(Medium medium);
    void eliminar(Medium medium);
    void descansar(Long mediumId);
    Espiritu invocar(Long mediumId, Long espirituId);
    List<Espiritu> espiritus(Long mediumId);
    void exorcizar(Long idMediumExorcista, Long idMediumAExorcizar);
    void mover(Long mediumId, Double latitud, Double longitud);
}