package org.example.lab.variant0.hibernate;

import org.example.lab.common.Repository;
import org.example.lab.variant0.CatChildRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * Hibernate репозиторий для сущности CatEntity
 */
public class CatHibernateRepository implements Repository<CatEntity>, CatChildRepository<CatEntity> {

    @Override
    public CatEntity save(CatEntity entity) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.persist(entity);
                transaction.commit();
                return entity;
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            }
        }
    }

    @Override
    public void deleteById(long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                CatEntity entity = session.get(CatEntity.class, id);
                if (entity != null) {
                    session.remove(entity);
                }
                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            }
        }
    }

    @Override
    public void deleteByEntity(CatEntity entity) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.remove(entity);
                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            }
        }
    }

    @Override
    public void deleteAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.createMutationQuery("delete from CatEntity").executeUpdate();
                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            }
        }
    }

    @Override
    public CatEntity update(CatEntity entity) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                CatEntity merged = session.merge(entity);
                transaction.commit();
                return merged;
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            }
        }
    }

    @Override
    public CatEntity getById(long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(CatEntity.class, id);
        }
    }

    @Override
    public List<CatEntity> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from CatEntity", CatEntity.class).list();
        }
    }

    @Override
    public List<CatEntity> getAllByVId(long ownerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from CatEntity c where c.ownerId = :ownerId", CatEntity.class)
                    .setParameter("ownerId", ownerId)
                    .list();
        }
    }
}
