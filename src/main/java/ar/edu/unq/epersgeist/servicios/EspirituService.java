package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

public interface EspirituService {
    Espiritu crear(Espiritu espiritu);
    Optional<Espiritu> recuperar(Long espirituId);
    List<Espiritu> recuperarTodos();
    void actualizar(Espiritu espiritu);
    void eliminar(Espiritu espiritu);
    Medium conectar(Long espirituId, Medium medium);
    Page<Espiritu> espiritusDemoniacos(Sort.Direction direccion, int pagina, int cantidadPorPagina);
    RealidadParalela dominar(Long espirituDominanteId, Long espirituADominarId);
}