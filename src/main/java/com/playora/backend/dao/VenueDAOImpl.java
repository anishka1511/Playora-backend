package com.playora.backend.dao;

import com.playora.backend.entity.Venue;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class VenueDAOImpl implements VenueDAO {

    @PersistenceContext
    EntityManager entityManager;


    @Override
    public void addVenue(Venue venue) {
        entityManager.persist(venue);
    }

    @Override
    public Venue findVenueById(Long id) {
       return entityManager.find(Venue.class, id);
    }

    @Override
    public List<Venue> findVenueByOwner(Long ownerId) {
        TypedQuery<Venue> query= entityManager.createQuery(
                "SELECT v FROM Venue v "+
                        "WHERE v.owner.id= :oid"
                , Venue.class);

        query.setParameter("oid", ownerId);
        return query.getResultList();
    }

    @Override
    public List<Venue> findAllVenues() {
        TypedQuery<Venue> query= entityManager.createQuery(
                "SELECT v FROM Venue v "
                , Venue.class);


        return query.getResultList();
    }

    @Override
    public List<Venue> findAllVenuesByCity(String city) {
        TypedQuery<Venue> query= entityManager.createQuery(
                "SELECT v FROM Venue v "+
                        "WHERE v.city= :city"
                , Venue.class);

        query.setParameter("city", city);
        return query.getResultList();
    }

    @Override
    public void deleteVenueById(Long id) {
        Venue venue = entityManager.find(Venue.class, id);

        if (venue != null) {
            entityManager.remove(venue);
        }
    }
}
