package com.playora.backend.dao;

import com.playora.backend.entity.Space;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SpaceDAOImpl implements SpaceDAO{

    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public void addSpace(Space space) {
        entityManager.persist(space);
    }

    @Override
    public Space findSpaceById(Long id) {
        return entityManager.find(Space.class, id);
    }

    @Override
    public List<Space> findSpacesBYVenue(Long venueId) {
        TypedQuery<Space>query= entityManager.createQuery(
                "SELECT s FROM Space s "+
                        "WHERE s.venue.id = :venueId",
                Space.class);

        query.setParameter("venueId", venueId);

        return query.getResultList();
    }

    @Override
    public void updateSpace(Space space) {
        entityManager.merge(space);

    }

    @Override
    public void deleteSpaceById(Long id) {
        Space space= entityManager.find(Space.class, id);

        if(space!=null){
            entityManager.remove(space);
        }
    }
}
