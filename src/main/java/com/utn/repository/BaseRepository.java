package com.utn.repository;

import com.utn.entities.Base;
import com.utn.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public abstract class BaseRepository<T extends Base> {

    private final Class<T> entityClass;
    protected final EntityManagerFactory emf;

    public BaseRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
        this.emf = JPAUtil.getEntityManagerFactory();
    }

    protected Class<T> getEntityClass() {
        return entityClass;
    }

    public T guardar(T entity) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            T entidadGuardada;

            if (entity.getId() == null) {
                em.persist(entity);
                entidadGuardada = entity;
            } else {
                entidadGuardada = em.merge(entity);
            }

            tx.commit();

            return entidadGuardada;

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public Optional<T> buscarPorId(Long id) {
        EntityManager em = emf.createEntityManager();

        try {
            T entidad = em.find(entityClass, id);
            return Optional.ofNullable(entidad);

        } finally {
            em.close();
        }
    }

    public List<T> listarActivos() {
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT e FROM " + getEntityClass().getSimpleName()
                    + " e WHERE e.eliminado = false";

            return em.createQuery(jpql, entityClass)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    public boolean eliminarLogico(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            T entidad = em.find(entityClass, id);

            if (entidad == null || entidad.isEliminado()) {
                tx.rollback();
                return false;
            }

            entidad.setEliminado(true);
            em.merge(entidad);

            tx.commit();

            return true;

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }
}