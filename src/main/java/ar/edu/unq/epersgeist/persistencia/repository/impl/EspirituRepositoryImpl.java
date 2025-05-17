package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EspirituRepositoryImpl implements EspirituRepository {

    private final EspirituDAO espirituDAO;

    public EspirituRepositoryImpl(EspirituDAO espirituDAO) {
        this.espirituDAO = espirituDAO;
    }

    @Override
    public Espiritu crear(Espiritu espiritu) {
        return espirituDAO.save(espiritu);
    }

    @Override
    public Optional<Espiritu> recuperar(Long espirituId) {
        return this.espirituDAO.findById(espirituId);
    }

    @Override
    public List<Espiritu> recuperarTodos() {
        return espirituDAO.espiritusOrdenados();
    }

    @Override
    public void actualizar(Espiritu espiritu) {
        espirituDAO.save(espiritu);
    }

    @Override
    public void eliminar(Espiritu espiritu) {
        espirituDAO.softDelete(espiritu.getId());
    }

    @Override
    public Page<Espiritu> espiritusDemoniacos(Sort.Direction direccion, int pagina, int cantidadPorPagina) {
        Sort sort = Sort.by(direccion, "nivelDeConexion");
        Pageable page = PageRequest.of(pagina - 1, cantidadPorPagina, sort);
        return espirituDAO.buscarEspiritusDemoniacos(page);
    }

    @Override
    public void verificarSiExisteEspiritu(Long id) {
        if (id == null || !espirituDAO.existsById(id)) {
            throw new EspirituNoEncontradoException();
        }
    }

    @Override
    public List<Espiritu> espiritusEn(Long id) {
        return espirituDAO.espiritusEn(id);
    }
}
