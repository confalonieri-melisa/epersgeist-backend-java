package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.Angelical;
import ar.edu.unq.epersgeist.modelo.Demoniaco;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface EspirituRepository {
    Espiritu crear(Espiritu espiritu);
    Optional<Espiritu> recuperar(Long espirituId);
    List<Espiritu> recuperarTodos();
    void actualizar(Espiritu espiritu);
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
}
