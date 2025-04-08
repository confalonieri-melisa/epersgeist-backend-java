package ar.edu.unq.epersgeist.persistencia.dao.impl;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class HibernateEspirituDAO extends HibernateDAO<Espiritu> implements EspirituDAO {

    public HibernateEspirituDAO() {
        super(Espiritu.class);
    }

    @Override
    public List<Espiritu> espiritusConectadosA(Long mediumId) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        String hql = "from Espiritu e where e.medium.id = :unMediumId";
        Query<Espiritu> query = session.createQuery(hql, Espiritu.class);
        query.setParameter("unMediumId", mediumId);
        return query.getResultList();
    }

    @Override
    public List<Espiritu> espiritusEn(Long ubicacionId) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        String hql = "from Espiritu e where e.ubicacion.id = :unaUbicacionId";
        Query<Espiritu> query = session.createQuery(hql, Espiritu.class);
        query.setParameter("unaUbicacionId", ubicacionId);
        return query.getResultList();
    }
}
