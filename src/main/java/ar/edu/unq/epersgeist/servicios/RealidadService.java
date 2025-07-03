package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.TipoEvento;

import java.util.List;

public interface RealidadService {
    RealidadParalela crear(RealidadParalela realidad);
    RealidadParalela recuperar(String realidadId);
    List<RealidadParalela> recuperarTodos();
    void actualizar(RealidadParalela realidad);
    void eliminar(String realidadId);
    RealidadParalela ultimaCreadaPorEvento(TipoEvento tipoEvento); // por si pinta
    int calcularCorrupcion(String realidadId);
}