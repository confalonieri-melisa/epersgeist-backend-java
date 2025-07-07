package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.exception.MismoIdException;
import ar.edu.unq.epersgeist.modelo.Comparacion;
import ar.edu.unq.epersgeist.modelo.Corrupcion;
import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.persistencia.repository.EventoRepository;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import ar.edu.unq.epersgeist.servicios.RealidadService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RealidadServiceImpl implements RealidadService {
    private final RealidadRepository realidadRepository;
    private final EventoRepository eventoRepository;

    public RealidadServiceImpl(RealidadRepository realidadRepository, EventoRepository eventoRepository) {
        this.realidadRepository = realidadRepository;
        this.eventoRepository = eventoRepository;
    }

    @Override
    public RealidadParalela crear(RealidadParalela realidad) {
        return realidadRepository.crear(realidad);
    }

    @Override
    public RealidadParalela recuperar(String realidadId) {
        realidadRepository.verificarSiExisteRealidad(realidadId);
        return realidadRepository.recuperar(realidadId);
    }

    @Override
    public List<RealidadParalela> recuperarTodos() {
        return realidadRepository.recuperarTodos();
    }

    @Override
    public void actualizar(RealidadParalela realidad) {
        realidadRepository.verificarSiExisteRealidad(realidad.getId());
        realidadRepository.actualizar(realidad);
    }

    @Override
    public void eliminar(String realidadId) {
        realidadRepository.verificarSiExisteRealidad(realidadId);
        realidadRepository.eliminar(realidadId);
    }

    @Override
    public Corrupcion calcularCorrupcion(String realidadId) {
        realidadRepository.verificarSiExisteRealidad(realidadId);

        var malaInfluencia = this.contarInfluenciaPorTipoDominante(realidadId, "Demoniaco");
        var buenaInfluencia = this.contarInfluenciaPorTipoDominante(realidadId, "Angelical");

        var corrupcion = (malaInfluencia * 20) - (buenaInfluencia * 10);

        var corrupcionFinal = Math.min(100, Math.max(0, corrupcion));

        return new Corrupcion(corrupcionFinal, malaInfluencia, buenaInfluencia);
    }

    public int contarInfluenciaPorTipoDominante(String realidadId, String tipoDominante) {
        var influencia = realidadRepository.contarInfluenciaEnEspiritus(realidadId, tipoDominante) +
                         realidadRepository.contarInfluenciaEnEventosWhatIf(realidadId, tipoDominante);

        return influencia;
    }

    @Override
    public RealidadParalela simularDominar(RealidadParalela realidad, Espiritu dominante, Espiritu dominado) {
        Evento evento = Evento.crearWhatIf(dominante, dominado);
        eventoRepository.crear(evento);

        realidad.agregarEvento(evento);
        realidadRepository.actualizar(realidad);

        return realidad;
    }

    @Override
    public List<RealidadParalela> lineaTemporal(String realidadId) {
        realidadRepository.verificarSiExisteRealidad(realidadId);

        return realidadRepository.lineaTemporal(realidadId);
    }

    @Override
    public RealidadParalela restaurarEstadoPrevio(String realidadId) {
        realidadRepository.verificarSiExisteRealidad(realidadId);

        return realidadRepository.restaurarEstadoPrevio(realidadId);
    }

    @Override
    public LocalDateTime ultimaModificacion(String realidadId) {
        realidadRepository.verificarSiExisteRealidad(realidadId);

        return realidadRepository.ultimaModificacion(realidadId);
    }

    @Override
    public Comparacion compararRealidades(String realidadIdA, String realidadIdB) {
        if (realidadIdA.equals(realidadIdB)) {
            throw new MismoIdException();
        }

        var realidadA = this.recuperar(realidadIdA);
        var realidadB = this.recuperar(realidadIdB);

        var corrupcionA = this.calcularCorrupcion(realidadIdA);
        var corrupcionB = this.calcularCorrupcion(realidadIdB);

        var comparacion = new Comparacion(realidadA, corrupcionA, realidadB, corrupcionB);

        return comparacion;
    }
}
