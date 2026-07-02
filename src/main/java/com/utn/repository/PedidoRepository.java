package com.utn.repository;

import com.utn.entities.Pedido;
import com.utn.enums.Estado;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class PedidoRepository extends BaseRepository<Pedido> {

    public PedidoRepository() {
        super(Pedido.class);
    }

    // Consulta JPQL: retorna todos los pedidos activos de un usuario dado su ID.
    // Filtra por eliminado = false para excluir pedidos dados de baja lógica.
    public List<Pedido> buscarPorUsuario(Long idUsuario) {
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT p FROM Usuario u JOIN u.pedidos p " +
                    "WHERE u.id = :uid AND p.eliminado = false";

            TypedQuery<Pedido> query = em.createQuery(jpql, Pedido.class);
            query.setParameter("uid", idUsuario);

            return query.getResultList();

        } finally {
            em.close();
        }
    }

    // Consulta JPQL: retorna todos los pedidos activos con un estado específico.
    // Útil para filtrar PENDIENTE, CONFIRMADO, TERMINADO o CANCELADO.
    public List<Pedido> buscarPorEstado(Estado estado) {
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT p FROM Pedido p " +
                    "WHERE p.estado = :estado AND p.eliminado = false";

            TypedQuery<Pedido> query = em.createQuery(jpql, Pedido.class);
            query.setParameter("estado", estado);

            return query.getResultList();

        } finally {
            em.close();
        }
    }
}