package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.estadistica.ClosenessResult;
import ar.edu.unq.epersgeist.modelo.estadistica.DegreeResult;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.dto.ConexionesNeoDTO;
import ar.edu.unq.epersgeist.persistencia.UbicacionMongo;

import java.util.List;
import java.util.Optional;

public interface UbicacionRepository {
    Ubicacion crear(Ubicacion ubicacion);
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
    void verificarCoordenadaEnUbicacion(Coordenada coordenada, Ubicacion ubicacion);
    Optional<Ubicacion> recuperarPorCoordenada(Coordenada coordDestino);
    List<Ubicacion> recuperarParaSnapshotSQL();
    List<ConexionesNeoDTO> recuperarParaSnapshotNeo();
    List<UbicacionMongo> recuperarParaSnapshotMongo();
}