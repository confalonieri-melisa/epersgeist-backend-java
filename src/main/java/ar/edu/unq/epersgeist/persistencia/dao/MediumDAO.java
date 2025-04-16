package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Medium;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediumDAO extends JpaRepository<Medium, Long> {

//    public List<Medium> mediumsSinEspiritusEn(Long ubicacionId) {
//        Session session = HibernateTransactionRunner.getCurrentSession();
//        String hql = "from Medium m where m.ubicacion.id = :unaUbicacionId and m.espiritus is empty";
//        Query<Medium> query = session.createQuery(hql, Medium.class);
//        query.setParameter("unaUbicacionId", ubicacionId);
//        return query.getResultList();
//    }


//    public void desvincularEspiritus(Long mediumId) {
//        Session session = HibernateTransactionRunner.getCurrentSession();
//        String hql = "update Espiritu e set e.medium = null where e.medium.id = :mediumId";
//        Query query = session.createQuery(hql);
//        query.setParameter("mediumId", mediumId);
//        query.executeUpdate();
//    }
}
