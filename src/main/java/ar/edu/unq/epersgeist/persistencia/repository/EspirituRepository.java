package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.persistencia.dto.PosicionDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface EspirituRepository {
    Espiritu crear(Espiritu espiritu);
    Optional<Espiritu> recuperar(Long espirituId);
    List<Espiritu> recuperarTodos();
    void actualizar(Espiritu espiritu);
    void actualizarPosicion(Espiritu espiritu);
    void actualizarPosicionDeTodos(Set<Espiritu> espiritus, Coordenada coordenada);
    void eliminar(Espiritu espiritu);
    Page<Espiritu> espiritusDemoniacos(Sort.Direction direccion, int pagina, int cantidadPorPagina);
    void verificarSiExisteEspiritu(Long espirituId);
    List<Espiritu> espiritusEn(Long ubicacionId);
    void desvincularEspiritus(Long mediumId);
    List<Espiritu> espiritusConectadosA(Long mediumId);
    List<Angelical> angelesConectadosA(Long mediumId);
    List<Demoniaco> demoniosConectadosA(Long mediumId);
    Long cantidadTotalDemoniosEn(Long ubicacionId);
    Long cantidadDemoniosLibresEn(Long ubicacionId);
    List<Long> buscarIDSantuarioCorrupto();
    List<Long> buscarIDMediumConMasDemonios(Long ubicacionID);
    Double distanciaEntreEspiritus(Long espirituId1, Long espirituId2);
    List<Espiritu> recuperarParaSnapshotSQL();
    List<PosicionDTO> recuperarParaSnapshotMongo();
}