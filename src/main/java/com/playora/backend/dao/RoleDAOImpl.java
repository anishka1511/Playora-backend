package com.playora.backend.dao;

import com.playora.backend.entity.Role;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

@Repository
public class RoleDAOImpl implements RoleDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Role getRoleByName(String roleName) {
        TypedQuery<Role> query= entityManager.createQuery(
                "SELECT r FROM Role r "+
                        "WHERE r.roleName= :rname",
                Role.class);
        query.setParameter("rname" , roleName);
        return query.getSingleResult();

    }
}
