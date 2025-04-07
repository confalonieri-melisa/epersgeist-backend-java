package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;
import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import java.util.List;

public class MediumServiceImpl implements MediumService {
    private final MediumDAO mediumDAO;

    public MediumServiceImpl(MediumDAO mediumDAO) {
        this.mediumDAO = mediumDAO;
    }

    @Override
    public Medium crear(Medium medium) {
        return HibernateTransactionRunner.runTrx(() -> mediumDAO.crear(medium));
    }

    @Override
    public Medium recuperar(Long mediumId) {
        return HibernateTransactionRunner.runTrx(() -> this.mediumDAO.recuperar(mediumId));
    }

    @Override
    public List<Medium> recuperarTodos() {
        return HibernateTransactionRunner.runTrx(() -> this.mediumDAO.recuperarTodos());
    }

    @Override
    public void actualizar(Medium medium) {
        HibernateTransactionRunner.runTrx(() -> {
            this.mediumDAO.actualizar(medium);
            return null;
        });
    }

    @Override
    public void eliminar(Medium medium) {
        HibernateTransactionRunner.runTrx(() -> {
            this.mediumDAO.eliminar(medium);
            return null;
        });
    }

    @Override
    public void eliminarTodos(){
        HibernateTransactionRunner.runTrx(() -> {
            this.mediumDAO.eliminarTodos();
            return null;
        });
    }

    @Override
    public void descansar(Long mediumId) {
        HibernateTransactionRunner.runTrx(() -> {
            Medium medium = this.mediumDAO.recuperar(mediumId);
            medium.descansar();
            Session session = HibernateTransactionRunner.getCurrentSession();
            String hql = "update Espiritu e set e.nivelDeConexion = e.nivelDeConexion + 5 where e.medium.id = :mediumId";
            MutationQuery query = session.createMutationQuery(hql);
            query.setParameter("mediumId", mediumId);
            query.executeUpdate();
            this.mediumDAO.actualizar(medium);
            return null;
        });
    }
}
