package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.Comparacion;
import ar.edu.unq.epersgeist.modelo.Corrupcion;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

import java.time.LocalDateTime;
import java.util.List;

public interface RealidadService {
    RealidadParalela crear(RealidadParalela realidad);
    RealidadParalela recuperar(String realidadId);
    List<RealidadParalela> recuperarTodos();
    void actualizar(RealidadParalela realidad);
    void eliminar(String realidadId);
    Corrupcion calcularCorrupcion(String realidadId);
    int contarInfluenciaPorTipoDominante(String realidadId, String tipoDominante);
    RealidadParalela simularDominar(RealidadParalela realidad, Espiritu dominante, Espiritu dominado);
    List<RealidadParalela> lineaTemporal(String realidadId);
    RealidadParalela restaurarEstadoPrevio(String realidadId);
    LocalDateTime ultimaModificacion(String realidadId);
    Comparacion compararRealidades(String realidadIdA, String realidadIdB);
}