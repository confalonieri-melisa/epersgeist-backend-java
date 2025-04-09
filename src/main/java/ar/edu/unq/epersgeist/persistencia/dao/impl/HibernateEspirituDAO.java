package ar.edu.unq.epersgeist.persistencia.dao.impl;

import ar.edu.unq.epersgeist.modelo.Angelical;
import ar.edu.unq.epersgeist.modelo.Demoniaco;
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
    public List<Angelical> angelesConectadosA(Long mediumId) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        String hql = "from Espiritu e where TYPE(e) = Angelical and e.medium.id = :unMediumId";
        Query<Angelical> query = session.createQuery(hql, Angelical.class);
        query.setParameter("unMediumId", mediumId);
        return query.getResultList();
    }

    @Override
    public List<Demoniaco> demoniosConectadosA(Long mediumId) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        String hql = "from Espiritu e where TYPE(e) = Demoniaco and e.medium.id = :unMediumId";
        Query<Demoniaco> query = session.createQuery(hql, Demoniaco.class);
        query.setParameter("unMediumId", mediumId);
        return query.getResultList();
    }

}
