package com.playora.backend.dao;

import com.playora.backend.entity.Venue;
import com.playora.backend.entity.VenueImage;

import java.util.List;


public interface VenueImageDAO {
    void addImage(VenueImage image);

    List<VenueImage> findImagesByVenue(Long venueId);
    void deleteImageById(Long imageId);

    void setPrimaryImage(Long venueId, Long imageId);

    VenueImage findImageByIdAndVenue(Long imageId, Long venueId);


}
