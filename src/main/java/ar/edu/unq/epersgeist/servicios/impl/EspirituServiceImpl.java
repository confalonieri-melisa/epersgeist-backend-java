package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.exception.EspirituFueraDeRangoException;
import ar.edu.unq.epersgeist.exception.PaginacionInvalidaException;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EspirituServiceImpl implements EspirituService {
    private final EspirituRepository espirituRepository;
    private final UbicacionRepository ubicacionRepository;
    private final RealidadRepository realidadRepository;

    public EspirituServiceImpl(EspirituRepository espirituRepository, UbicacionRepository ubicacionRepository, RealidadRepository realidadRepository) {
        this.espirituRepository = espirituRepository;
        this.ubicacionRepository = ubicacionRepository;
        this.realidadRepository = realidadRepository;
    }

    @Override
    public Espiritu crear(Espiritu espiritu) {
        ubicacionRepository.verificarCoordenadaEnUbicacion(espiritu.getCoordenada(), espiritu.getUbicacion());

        return espirituRepository.crear(espiritu);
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

    @Override
    public RealidadParalela dominar(Long espirituDominanteId, Long espirituADominarId) {
        Espiritu espirituDominante = espirituRepository.recuperar(espirituDominanteId)
                .orElseThrow(EspirituNoEncontradoException::new);
        Espiritu espirituADominar = espirituRepository.recuperar(espirituADominarId)
                .orElseThrow(EspirituNoEncontradoException::new);

        this.verificarDistanciaCorrecta(espirituDominanteId, espirituADominarId);

        espirituDominante.dominarEspiritu(espirituADominar);
        this.espirituRepository.actualizar(espirituDominante);

        return realidadRepository.bifurcarRealidad(espirituDominante, espirituADominarId, espirituRepository.recuperarTodos());
    }

    private void verificarDistanciaCorrecta(Long espirituDominanteId, Long espirituADominarId) {
        Double distancia = espirituRepository.distanciaEntreEspiritus(espirituDominanteId, espirituADominarId);

        if (distancia < 2.0 || distancia > 5.0){
            throw new EspirituFueraDeRangoException();
        }
    }
}