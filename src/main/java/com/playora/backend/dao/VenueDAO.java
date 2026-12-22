package com.playora.backend.dao;

import com.playora.backend.entity.Venue;

import java.util.List;

public interface VenueDAO {
     void addVenue(Venue venue);

     Venue findVenueById(Long id);
     List<Venue> findVenueByOwner(Long ownerId);
     List<Venue> findAllVenues();
     List<Venue> findAllVenuesByCity(String city);


     void deleteVenueById(Long id);
}
