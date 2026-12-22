package com.playora.backend.service;

import com.playora.backend.dto.VenueRequest;
import com.playora.backend.entity.Venue;

import java.util.List;

public interface VenueService {
    void registerVenue(VenueRequest request);

    Venue findVenueById(Long id);
    List<Venue> findVenueByOwner(Long ownerId);
    List<Venue> findAllVenues();
    List<Venue> findAllVenuesByCity(String city);


    void deleteVenueById(Long id);

}
