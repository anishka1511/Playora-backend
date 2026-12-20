package com.playora.backend.dao;

import com.playora.backend.entity.Role;
import com.playora.backend.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDAOImpl implements UserDAO{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public User getUserById(Long id) {
        return entityManager.find(User.class, id);
    }

    @Override
    public List<User> findByEmail(String email) {
        TypedQuery<User> query= entityManager.createQuery(
                "SELECT u FROM User u "+
                        "WHERE u.email= :uemail",
                User.class);
        query.setParameter("uemail" , email);
        return query.getResultList();
    }

    @Override
    public void saveUser(User user) {
        entityManager.persist(user);

    }
}
