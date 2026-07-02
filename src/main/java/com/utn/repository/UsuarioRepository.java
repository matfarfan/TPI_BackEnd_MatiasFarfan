package com.utn.repository;

import com.utn.entities.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class UsuarioRepository extends BaseRepository<Usuario> {

    public UsuarioRepository() {
        super(Usuario.class);
    }

    //Consulta JPQL: busca un usuario activo por su dirección de correo electrónico.
    //Retorna Optional para manejar el caso en que el mail no esté registrado.
    public Optional<Usuario> buscarPorMail(String mail) {
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT u FROM Usuario u " +
                    "WHERE u.mail = :mail AND u.eliminado = false";

            TypedQuery<Usuario> query = em.createQuery(jpql, Usuario.class);
            query.setParameter("mail", mail);

            List<Usuario> usuarios = query.getResultList();

            if (usuarios.isEmpty()) {
                return Optional.empty();
            }

            return Optional.of(usuarios.get(0));

        } finally {
            em.close();
        }
    }
}