package com.playora.backend.dao;


import com.playora.backend.entity.Sport;
import com.playora.backend.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SportDAOImpl implements SportDAO{

    @PersistenceContext
    EntityManager entityManager;




    @Override
    public List<Sport> findAllSports() {
        TypedQuery<Sport> query= entityManager.createQuery(
                "SELECT s FROM Sport s ",
                Sport.class);

        return query.getResultList();
    }

    @Override
    public Sport findSportById(Long id) {
        return entityManager.find(Sport.class, id);
    }
}
