package ar.edu.unq.epersgeist.persistencia.repository;

import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.TipoEvento;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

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
    RealidadParalela ultimaCreadaPorEvento(TipoEvento tipoEvento);
    int contarPorTipoDominante(String realidadId, String tipoDominante);
    int contarPorTipoDominanteEnWhatIf(String realidadId, String tipoDominante);
}
