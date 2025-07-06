package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Evento;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.TipoEvento;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.persistencia.repository.EventoRepository;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import ar.edu.unq.epersgeist.servicios.RealidadService;
import org.springframework.stereotype.Service;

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
    public RealidadParalela ultimaCreadaPorEvento(TipoEvento tipoEvento) {
        return realidadRepository.ultimaCreadaPorEvento(tipoEvento);
    }

    @Override
    public int calcularCorrupcion(String realidadId) {
        realidadRepository.verificarSiExisteRealidad(realidadId);

        var corrupcionInicial = this.calcularCorrupcionInicial(realidadId);

        var corrupcionWhatIf = this.calcularCorrupcionWhatIf(realidadId);

        return Math.min(100, Math.max(0, corrupcionInicial + corrupcionWhatIf));
    }

    private int calcularCorrupcionInicial(String realidadId) {
        var malaInfluencia = realidadRepository.contarPorTipoDominante(realidadId, "Demoniaco");
        var buenaInfluencia = realidadRepository.contarPorTipoDominante(realidadId, "Angelical");

        var corrupcion = malaInfluencia - buenaInfluencia;

        return Math.min(100, Math.max(0, corrupcion));
    }

    private int calcularCorrupcionWhatIf(String realidadId) {
        var malaInfluencia = realidadRepository.contarPorTipoDominanteEnWhatIf(realidadId, "Demoniaco");
        var buenaInfluencia = realidadRepository.contarPorTipoDominanteEnWhatIf(realidadId, "Angelical");

        var corrupcion = malaInfluencia - buenaInfluencia;

        return Math.min(100, Math.max(0, corrupcion));
    }

    @Override
    public RealidadParalela simularDominar(RealidadParalela realidad, Espiritu dominante, Espiritu dominado) {
        Evento evento = Evento.crearWhatIf(dominante, dominado);
        eventoRepository.crear(evento);

        realidad.agregarEvento(evento);

        realidadRepository.actualizar(realidad);

        return realidad;
    }
}
