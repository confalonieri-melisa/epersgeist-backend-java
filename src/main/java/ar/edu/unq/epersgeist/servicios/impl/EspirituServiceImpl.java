package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Direccion;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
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
            throw new NoSuchElementException("No existe el espiritu");
        }
        this.espirituDAO.save(espiritu);
    }

    @Override
    public void eliminar(Espiritu espiritu) {
        this.espirituDAO.delete(espiritu);
    }

    @Override
    public Medium conectar(Long espirituId, Medium medium) {
        Espiritu espiritu = this.espirituDAO.findById(espirituId)
                .orElseThrow(() -> new NoSuchElementException("Espiritu no encontrado"));
        espiritu.aumentarConexion(medium);
        this.espirituDAO.save(espiritu);
        return medium;
    }

    @Override
    public List<Espiritu> espiritusDemoniacos(Direccion direccion, int pagina, int cantidadPorPagina) {

        Sort sorted = direccion == Direccion.ASCENDENTE
                    ? Sort.by("nivelDeConexion").ascending()
                    : Sort.by("nivelDeConexion").descending();

        Pageable page = PageRequest.of(pagina - 1, cantidadPorPagina, sorted);

        return espirituDAO.buscarEspiritusDemoniacos(page).getContent();

        //si vamos a hacer el PageDTO esta bueno el pageable porque ya tiene toda la data que me importa (+ el orden)
    }

}
