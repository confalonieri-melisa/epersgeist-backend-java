package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Direccion;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.exception.PaginacionInvalidaException;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;

import java.util.List;

public class EspirituServiceImpl implements EspirituService {
    private final EspirituDAO espirituDAO;

    public EspirituServiceImpl(EspirituDAO espirituDAO) {
        this.espirituDAO = espirituDAO;
    }

    @Override
    public Espiritu crear(Espiritu espiritu) {
        return HibernateTransactionRunner.runTrx(() -> espirituDAO.crear(espiritu));
    }

    @Override
   public Espiritu recuperar(Long espirituId) {
        return HibernateTransactionRunner.runTrx(() -> this.espirituDAO.recuperar(espirituId));
   }

    @Override
    public List<Espiritu> recuperarTodos() {
        return HibernateTransactionRunner.runTrx(() -> this.espirituDAO.recuperarTodos());
    }

    @Override
    public void actualizar(Espiritu espiritu) {
        HibernateTransactionRunner.runTrx(() -> {
            this.espirituDAO.actualizar(espiritu);
            return null;
        });
    }

    @Override
    public void eliminar(Espiritu espiritu) {
        HibernateTransactionRunner.runTrx(() -> {
            this.espirituDAO.eliminar(espiritu);
            return null;
        });
    }

    @Override
    public void eliminarTodos(){
        HibernateTransactionRunner.runTrx(() -> {
            this.espirituDAO.eliminarTodos();
            return null;
        });
    }

    @Override
    public Medium conectar(Long espirituId, Medium medium) {
        return HibernateTransactionRunner.runTrx(() -> {
            Espiritu espiritu = espirituDAO.recuperar(espirituId);
            espiritu.aumentarConexion(medium);
            espirituDAO.actualizar(espiritu);
            return medium;
        });
    }

    @Override
    public List<Espiritu> espiritusDemoniacos(Direccion direccion, int pagina, int cantidadPorPagina) {
        if (pagina <= 0 || cantidadPorPagina < 0) {
            throw new PaginacionInvalidaException();
        }
        return HibernateTransactionRunner.runTrx(() -> {
            List<Espiritu> espiritus = this.espirituDAO.espiritusDemoniacos(direccion, pagina, cantidadPorPagina);
            return espiritus;
        });
    }

}
