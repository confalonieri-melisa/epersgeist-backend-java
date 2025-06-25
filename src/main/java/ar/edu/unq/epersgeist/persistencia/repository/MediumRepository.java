package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.persistencia.dto.PosicionDTO;

import java.util.List;
import java.util.Optional;

public interface MediumRepository {
    Medium crear(Medium medium);
    Optional<Medium> recuperar(Long mediumId);
    List<Medium> recuperarTodos();
    void actualizar(Medium medium);
    void actualizarPosicion(Medium medium);
    void eliminar(Medium medium);
    void verificarSiExisteMedium(Long mediumId);
    List<Medium> mediumsEn(Long ubicacionId);
    List<Medium> mediumsSinEspiritusEn(Long ubicacionId);
    Double distanciaEntreMediumYEspiritu(Long mediumId, Long espirituId);
    void verificarQuePuedeMoverA(Medium medium, Coordenada coordDestino);
    List<Medium> recuperarParaSnapshotSQL();
    List<PosicionDTO> recuperarParaSnapshotMongo();
}