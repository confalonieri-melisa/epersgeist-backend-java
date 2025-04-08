package ar.edu.unq.epersgeist.persistencia.dao.impl;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class HibernateMediumDAO extends HibernateDAO<Medium> implements MediumDAO {

    public HibernateMediumDAO() { super(Medium.class); }

    @Override
    public List<Medium> mediumsSinEspiritusEn(Long ubicacionId) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        String hql = "from Medium m where m.ubicacion.id = :unaUbicacionId and m.espiritus is empty";
        Query<Medium> query = session.createQuery(hql, Medium.class);
        query.setParameter("unaUbicacionId", ubicacionId);
        return query.getResultList();
    }

    @Override
    public void desvincularEspiritus(Long mediumId) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        String hql = "update Espiritu e set e.medium = null where e.medium.id = :mediumId";
        Query query = session.createQuery(hql);
        query.setParameter("mediumId", mediumId);
        query.executeUpdate();
    }
}
