package ar.edu.unq.epersgeist.persistencia.dao.impl;

import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Collection;
import java.util.List;

public class HibernateDAO<T> {

    private final Class<T> entityType;

    public HibernateDAO(Class<T> entityType) {
        this.entityType = entityType;
    }

    public T crear(T entity) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        session.save(entity);
        return entity;
    }

    public T recuperar(Long id) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        return session.get(entityType, id);
    }

    public void actualizar(T entity) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        session.update(entity);
    }

    public List<T> recuperarTodos() {
        Session session = HibernateTransactionRunner.getCurrentSession();
        String hql = "select t from " + entityType.getSimpleName() + " t order by t.nombre asc";
        Query<T> query = session.createQuery(hql, entityType);
        return query.getResultList();
    }

    public void eliminar(T entity) {
        Session session = HibernateTransactionRunner.getCurrentSession();
        session.remove(entity);
    }

    public void eliminarTodos() {
        Session session = HibernateTransactionRunner.getCurrentSession();
        session.createQuery("delete from " + entityType.getSimpleName()).executeUpdate();
    }
}