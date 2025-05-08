package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.exception.PaginacionInvalidaException;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EspirituServiceImpl implements EspirituService {
    private final EspirituDAO espirituDAO;

    public EspirituServiceImpl(EspirituDAO espirituDAO) {
        this.espirituDAO = espirituDAO;
    }

    @Override
    public Espiritu crear(Espiritu espiritu) {
        return this.espirituDAO.save(espiritu);
    }

    @Override
    public Optional<Espiritu> recuperar(Long espirituId) {
        return this.espirituDAO.findById(espirituId);
   }

    @Override
    public List<Espiritu> recuperarTodos() {
        return this.espirituDAO.espiritusOrdenados();
    }

    @Override
    public void actualizar(Espiritu espiritu) {
        if (espiritu.getId() == null) {
            throw new EspirituNoEncontradoException();
        }
        this.espirituDAO.save(espiritu);
    }

    @Override
    public void eliminar(Espiritu espiritu) {
        if(espiritu.getId() == null) {
            throw new EspirituNoEncontradoException();
        }
        espirituDAO.softDelete(espiritu.getId());
    }

    @Override
    public Medium conectar(Long espirituId, Medium medium) {
        Espiritu espiritu = this.espirituDAO.findById(espirituId)
                .orElseThrow(EspirituNoEncontradoException::new);
        espiritu.aumentarConexion(medium);
        this.espirituDAO.save(espiritu);
        return medium;
    }

    @Override
    public Page<Espiritu> espiritusDemoniacos(Sort.Direction direccion, int pagina, int cantidadPorPagina) {
        if (pagina <= 0 || cantidadPorPagina <= 0) {
            throw new PaginacionInvalidaException();
        }
        Sort sort = Sort.by(direccion, "nivelDeConexion");
        Pageable page = PageRequest.of(pagina - 1, cantidadPorPagina, sort);
        return espirituDAO.buscarEspiritusDemoniacos(page);
    }
}
