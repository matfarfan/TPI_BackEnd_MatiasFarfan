package com.utn.repository;

import com.utn.entities.Producto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import com.utn.entities.Categoria;
import com.utn.util.JPAUtil;


import java.util.List;

public class ProductoRepository extends BaseRepository<Producto> {

    public ProductoRepository() {
        super(Producto.class);
    }

    //Busca productos activos que pertenecen a una categoría específica.
    //Recibe el ID de la categoría elegida por el usuario.
    public List<Producto> buscarPorCategoria(Long categoriaId) {
        //Abrimos una conexión para poder consultar la base de datos.
        EntityManager em = emf.createEntityManager();

        try {
            //JPQL:
            //Busca todos los productos activos asociados a la categoría indicada.
            //Se filtra por el ID de la categoría y por eliminado = false.
            String jpql = "SELECT p FROM Categoria c " +
                    "JOIN c.productos p " +
                    "WHERE c.id = :categoriaId " +
                    "AND p.eliminado = false";

            //Convertimos el texto JPQL en una consulta que JPA puede ejecutar.
            //Indicamos que esperamos recibir objetos de tipo Producto.
            TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);

            //Reemplaza el parámetro :categoriaId por el valor ID recibido en el método.
            query.setParameter("categoriaId", categoriaId);

            //Ejecuta la búsqueda y devolvemos la lista encontrada con todos los productos.
            return query.getResultList();

        } finally {
            //cerramos la conexión
            em.close();
        }
    }

    public Producto guardarEnCategoria(Long categoriaId, Producto producto) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            em.getTransaction().begin();

            Categoria categoria = em.find(Categoria.class, categoriaId);

            if (categoria == null || categoria.isEliminado()) {
                throw new IllegalArgumentException("La categoría seleccionada no existe o está dada de baja.");
            }

            em.persist(producto);
            categoria.agregarProducto(producto);

            em.getTransaction().commit();

            return producto;

        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }
}

