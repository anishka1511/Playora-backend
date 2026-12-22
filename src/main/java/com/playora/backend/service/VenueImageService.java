package com.playora.backend.service;

import com.playora.backend.entity.Venue;
import com.playora.backend.entity.VenueImage;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface VenueImageService {

    public void uploadImages(Long venueId, List<MultipartFile> files);
    public List<VenueImage> getImagesByVenue(Long venueId);
    public
    void deleteImage(Long venueId, Long imageId);

    public void changePrimaryImage(Long venueId, Long imageId);

}
