package com.playora.backend.dao;

import com.playora.backend.entity.VenueImage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class VenueImageDAOImpl implements VenueImageDAO{

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public void addImage(VenueImage image) {
        entityManager.persist(image);
    }

    @Override
    public List<VenueImage> findImagesByVenue(Long venueId) {
        TypedQuery<VenueImage> query= entityManager.createQuery(
                "SELECT vi FROM VenueImage vi "+
                        "WHERE vi.venue.id= :id"
                , VenueImage.class);

        query.setParameter("id", venueId);
        return query.getResultList();
    }

    @Override
    public void deleteImageById(Long imageId) {
        VenueImage img= entityManager.find( VenueImage.class, imageId);

        if(img!=null){
            entityManager.remove(img);
        }
    }

    @Override
    public void setPrimaryImage(Long venueId, Long imageId) {
        entityManager.createQuery(
                "UPDATE VenueImage vi "+
                        "SET vi.isPrimary = false " +
                        "WHERE vi.venue.id =:id"

        ).setParameter("id", venueId)
                .executeUpdate();

        entityManager.createQuery(
                        "UPDATE VenueImage vi "+
                                "SET vi.isPrimary = true " +
                                "WHERE vi.id =:imgId AND vi.venue.id = :id"

                ).setParameter("imgId", imageId)
                .setParameter("id", venueId)
                .executeUpdate();


    }

    @Override
    public VenueImage findImageByIdAndVenue(Long imageId, Long venueId) {
       TypedQuery<VenueImage> query= entityManager.createQuery(
                       "SELECT VenueImage vi "+
                               "WHERE vi.venue.id =:id AND vi.id=:imageId ",
               VenueImage.class);


               query.setParameter("id", venueId);
               query.setParameter("imageId", imageId);

               List<VenueImage> images= query.getResultList();
               if(images.isEmpty()){
                   return null;
               }
               return  images.getFirst();
    }
}
