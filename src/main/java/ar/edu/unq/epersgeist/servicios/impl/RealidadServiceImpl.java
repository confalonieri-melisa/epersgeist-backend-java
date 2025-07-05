package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.TipoEvento;
import ar.edu.unq.epersgeist.persistencia.repository.RealidadRepository;
import ar.edu.unq.epersgeist.servicios.RealidadService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RealidadServiceImpl implements RealidadService {
    private final RealidadRepository realidadRepository;

    public RealidadServiceImpl(RealidadRepository realidadRepository) {
        this.realidadRepository = realidadRepository;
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
        var malaInfluencia = realidadRepository.contarPorTipoDominante(realidadId, "Demoniaco");
        var buenaInfluencia = realidadRepository.contarPorTipoDominante(realidadId, "Angelical");
        var corrupcion = malaInfluencia - buenaInfluencia;
        return Math.min(100, Math.max(0, corrupcion));
    }
}
