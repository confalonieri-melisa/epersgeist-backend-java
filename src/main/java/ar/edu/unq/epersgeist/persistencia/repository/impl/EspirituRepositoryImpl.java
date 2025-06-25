package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.Entidad;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.persistencia.dto.PosicionDTO;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.PosicionDAO;
import ar.edu.unq.epersgeist.persistencia.mapper.GeoMapper;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class EspirituRepositoryImpl implements EspirituRepository {

    private final EspirituDAO espirituDAO;
    private final PosicionDAO posicionDAO;
    private final GeoMapper geoMapper;

    public EspirituRepositoryImpl(EspirituDAO espirituDAO , PosicionDAO posicionDAO, GeoMapper geoMapper) {
        this.espirituDAO = espirituDAO;
        this.posicionDAO = posicionDAO;
        this.geoMapper = geoMapper;
    }

    @Override
    public Espiritu crear(Espiritu espiritu) {
        var persistido = espirituDAO.save(espiritu);
        persistido.setCoordenada(espiritu.getCoordenada());

        GeoJsonPoint point = geoMapper.toPoint(espiritu.getCoordenada());
        PosicionDTO posicion = PosicionDTO.builder().idSQL(persistido.getId()).entidad(Entidad.ESPIRITU).coordenada(point).build();
        posicionDAO.save(posicion);

        return persistido;
    }

    @Override
    public Optional<Espiritu> recuperar(Long espirituId) {
        return espirituDAO.findById(espirituId)
                .map(espiritu -> {
                    PosicionDTO posicion = posicionDAO.findByIdSQLAndEntidad(espirituId, Entidad.ESPIRITU).get();
                    Coordenada coordenada = geoMapper.fromPoint(posicion.getCoordenada());
                    espiritu.setCoordenada(coordenada);
                    return espiritu;
                });
    }

    @Override
    public List<Espiritu> recuperarTodos() {
        return espirituDAO.espiritusOrdenados();
    }

    @Override
    public void actualizar(Espiritu espiritu) {
        espirituDAO.save(espiritu);

        GeoJsonPoint point = geoMapper.toPoint(espiritu.getCoordenada());
        PosicionDTO posicion = posicionDAO.findByIdSQLAndEntidad(espiritu.getId(), Entidad.ESPIRITU).get();
        posicion.setCoordenada(point);
        posicionDAO.save(posicion);
    }

    @Override
    public void actualizarPosicion(Espiritu espiritu) {
        espirituDAO.save(espiritu);

        GeoJsonPoint point = geoMapper.toPoint(espiritu.getCoordenada());
        PosicionDTO posicion = posicionDAO.findByIdSQLAndEntidad(espiritu.getId(), Entidad.ESPIRITU).get();
        posicion.setCoordenada(point);
        posicionDAO.save(posicion);
    }

    @Override
    public void actualizarPosicionDeTodos(Set<Espiritu> espiritus, Coordenada coordenada) {
        List<Long> ids = espiritus.stream().map(Espiritu::getId).collect(Collectors.toList());
        GeoJsonPoint point = geoMapper.toPoint(coordenada);

        List<PosicionDTO> posiciones = posicionDAO.findAllByIdSQLAndEntidad(ids, Entidad.ESPIRITU);
        posiciones.forEach(posicion -> {posicion.setCoordenada(point);});
        posicionDAO.saveAll(posiciones);
    }

    @Override
    public void eliminar(Espiritu espiritu) {
        espirituDAO.softDelete(espiritu.getId());
        posicionDAO.deleteByIdSQLAndEntidad(espiritu.getId(), Entidad.ESPIRITU);
    }

    @Override
    public Page<Espiritu> espiritusDemoniacos(Sort.Direction direccion, int pagina, int cantidadPorPagina) {
        Sort sort = Sort.by(direccion, "nivelDeConexion");
        Pageable page = PageRequest.of(pagina - 1, cantidadPorPagina, sort);
        return espirituDAO.buscarEspiritusDemoniacos(page);
    }

    @Override
    public void verificarSiExisteEspiritu(Long espirituId) {
        if (espirituId == null || !espirituDAO.existsById(espirituId)) {
            throw new EspirituNoEncontradoException();
        }
    }

    @Override
    public List<Espiritu> espiritusEn(Long ubicacionId) {
        return espirituDAO.espiritusEn(ubicacionId);
    }

    @Override
    public void desvincularEspiritus(Long mediumId) {
        espirituDAO.desvincularEspiritus(mediumId);
    }

    @Override
    public List<Espiritu> espiritusConectadosA(Long mediumId) {
        return espirituDAO.espiritusConectadosA(mediumId);
    }

    @Override
    public List<Angelical> angelesConectadosA(Long mediumId) {
        return espirituDAO.angelesConectadosA(mediumId);
    }

    @Override
    public List<Demoniaco> demoniosConectadosA(Long mediumId) {
        return espirituDAO.demoniosConectadosA(mediumId);
    }

    @Override
    public Long cantidadTotalDemoniosEn(Long ubicacionId) {
        return espirituDAO.cantidadTotalDemoniosEn(ubicacionId);
    }

    @Override
    public Long cantidadDemoniosLibresEn(Long ubicacionId) {
        return espirituDAO.cantidadDemoniosLibresEn(ubicacionId);
    }

    @Override
    public List<Long> buscarIDSantuarioCorrupto() {
        return espirituDAO.buscarIDSantuarioCorrupto(PageRequest.of(0, 1));
    }

    @Override
    public List<Long> buscarIDMediumConMasDemonios(Long ubicacionID) {
        return espirituDAO.buscarIDMediumConMasDemonios(ubicacionID, PageRequest.of(0, 1));
    }

    @Override
    public Double distanciaEntreEspiritus(Long espirituId1, Long espirituId2) {
        var posicion1 = posicionDAO.findByIdSQLAndEntidad(espirituId1, Entidad.ESPIRITU)
            .orElseThrow(EspirituNoEncontradoException::new);

        return posicionDAO.calcularDistancia(posicion1.getCoordenada(), espirituId2, Entidad.ESPIRITU);
    }

    @Override
    public List<Espiritu> recuperarParaSnapshotSQL() {
        return espirituDAO.recuperarParaSnapshot();
    }

    @Override
    public List<PosicionDTO> recuperarParaSnapshotMongo() {
        return posicionDAO.findAllByEntidad(Entidad.ESPIRITU);
    }
}