package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.controller.dto.CoordenadaDTO;
import ar.edu.unq.epersgeist.exception.PaginacionInvalidaException;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.persistencia.mapper.GeoMapper;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.PosicionRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EspirituServiceImpl implements EspirituService {
    private final EspirituRepository espirituRepository;
    private final UbicacionRepository ubicacionRepository;
    private final PosicionRepository posicionRepository;
    private final GeoMapper geoMapper;

    public EspirituServiceImpl(EspirituRepository espirituRepository, UbicacionRepository ubicacionRepository,
                               PosicionRepository posicionRepository, GeoMapper geoMapper) {
        this.espirituRepository = espirituRepository;
        this.ubicacionRepository = ubicacionRepository;
        this.posicionRepository = posicionRepository;
        this.geoMapper = geoMapper;
    }

    @Override
    public Espiritu crear(Espiritu espiritu, CoordenadaDTO coordenadaDTO) {
        GeoJsonPoint coordenada = geoMapper.toPoint(coordenadaDTO);
        ubicacionRepository.verificarCoordenadaEnUbicacion(coordenada, espiritu.getUbicacion());

        var persistida = espirituRepository.crear(espiritu);
        posicionRepository.guardar(persistida.getId(), "Espiritu", coordenada);

        return persistida;
    }

    @Override
    public Optional<Espiritu> recuperar(Long espirituId) {
        return espirituRepository.recuperar(espirituId);
   }

    @Override
    public List<Espiritu> recuperarTodos() {
        return this.espirituRepository.recuperarTodos();
    }

    @Override
    public void actualizar(Espiritu espiritu) {
        espirituRepository.verificarSiExisteEspiritu(espiritu.getId());
        this.espirituRepository.actualizar(espiritu);
    }

    @Override
    public void eliminar(Espiritu espiritu) {
        espirituRepository.verificarSiExisteEspiritu(espiritu.getId());
        espirituRepository.eliminar(espiritu);
        posicionRepository.eliminar(espiritu.getId(), "Espiritu");
    }

    @Override
    public Medium conectar(Long espirituId, Medium medium) {
        Espiritu espiritu = espirituRepository.recuperar(espirituId)
                .orElseThrow(EspirituNoEncontradoException::new);
        espiritu.aumentarConexion(medium);
        this.espirituRepository.actualizar(espiritu);
        return medium;
    }

    @Override
    public Page<Espiritu> espiritusDemoniacos(Sort.Direction direccion, int pagina, int cantidadPorPagina) {
        if (pagina <= 0 || cantidadPorPagina <= 0) {
            throw new PaginacionInvalidaException();
        }
        return espirituRepository.espiritusDemoniacos(direccion, pagina, cantidadPorPagina);
    }
}
