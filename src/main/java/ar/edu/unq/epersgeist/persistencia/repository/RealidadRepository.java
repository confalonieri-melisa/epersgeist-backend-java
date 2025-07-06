package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

import java.time.LocalDateTime;
import java.util.List;

public interface RealidadRepository {
    RealidadParalela crear(RealidadParalela realidad);
    RealidadParalela recuperar(String realidadId);
    List<RealidadParalela> recuperarTodos();
    void actualizar(RealidadParalela realidad);
    void eliminar(String realidadId);
    void verificarSiExisteRealidad(String realidadId);
    void deleteAll();
    RealidadParalela bifurcarRealidad(Espiritu dominante, Espiritu dominado, List<Espiritu> espiritus);
    int contarInfluenciaEnEspiritus(String realidadId, String tipoDominante);
    int contarInfluenciaEnEventosWhatIf(String realidadId, String tipoDominante);
    List<RealidadParalela> lineaTemporal(String realidadId);
    RealidadParalela restaurarEstadoPrevio(String realidadId);
    LocalDateTime ultimaModificacion(String realidadId);
}
