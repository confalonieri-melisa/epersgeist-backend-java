package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Direccion;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.exception.PaginacionInvalidaException;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import jakarta.transaction.Transactional;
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
    public void eliminar(Espiritu espiritu) {
        this.espirituDAO.delete(espiritu);
    }


//    @Override
//    public Medium conectar(Long espirituId, Medium medium) {
//        return HibernateTransactionRunner.runTrx(() -> {
//            Espiritu espiritu = espirituDAO.recuperar(espirituId);
//            espiritu.aumentarConexion(medium);
//            espirituDAO.actualizar(espiritu);
//            return medium;
//        });
//    }
//
//    @Override
//    public List<Espiritu> espiritusDemoniacos(Direccion direccion, int pagina, int cantidadPorPagina) {
//        if (pagina <= 0 || cantidadPorPagina < 0) {
//            throw new PaginacionInvalidaException();
//        }
//        return HibernateTransactionRunner.runTrx(() -> {
//            List<Espiritu> espiritus = this.espirituDAO.espiritusDemoniacos(direccion, pagina, cantidadPorPagina);
//            return espiritus;
//        });
//    }

}
