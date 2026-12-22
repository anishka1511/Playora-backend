package com.playora.backend.service;

import com.playora.backend.dao.VenueDAO;
import com.playora.backend.dao.VenueImageDAO;
import com.playora.backend.entity.Venue;
import com.playora.backend.entity.VenueImage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class VenueImageServiceImpl implements VenueImageService{
    private final VenueDAO venueDAO;
    private final CloudinaryService cloudinaryService;
    private final VenueImageDAO venueImageDAO;

    public VenueImageServiceImpl(VenueDAO venueDAO, CloudinaryService cloudinaryService, VenueImageDAO venueImageDAO) {
        this.venueDAO = venueDAO;
        this.cloudinaryService = cloudinaryService;
        this.venueImageDAO = venueImageDAO;
    }

    @Override
    public void uploadImages(Long venueId, List<MultipartFile> files) {
        Venue venue= venueDAO.findVenueById(venueId);
        if(venue==null){
            throw new IllegalArgumentException("Venue not found");

        }
        for(MultipartFile file: files){
            try{
                Map result= cloudinaryService.uploadImage(file);

                String imageUrl= result.get("secure_url").toString();
                String publicId= result.get("public_id").toString();


                VenueImage image= new VenueImage(
                        imageUrl,
                        publicId,
                        false
                );

                venue.addImage(image);

                venueImageDAO.addImage(image);

            }catch (IOException e){
                throw new RuntimeException("Image Upload failed", e);
            }
        }
    }

    @Override
    public List<VenueImage> getImagesByVenue(Long venueId) {
        Venue venue= venueDAO.findVenueById(venueId);
        if(venue== null){
            throw new IllegalArgumentException("Venue not found");
        }
        return venueImageDAO.findImagesByVenue(venueId);
    }

    @Override
    @Transactional
    public void deleteImage(Long venueId, Long imageId) {
        Venue venue= venueDAO.findVenueById(venueId);

        if(venue== null){
            throw new IllegalArgumentException("Venue not found");
        }


        VenueImage imageToDelete= venueImageDAO.findImageByIdAndVenue( imageId, venueId);

        if(imageToDelete==null){
            throw new IllegalArgumentException("Image not found");
        }
        try {
           cloudinaryService.deleteImage(imageToDelete.getPublicId());
        }catch (IOException e){
            throw new RuntimeException("Image deletion failed", e);
        }

        venueImageDAO.deleteImageById(imageId);
    }

    @Override
    @Transactional
    public void changePrimaryImage(Long venueId, Long imageId) {
        Venue venue= venueDAO.findVenueById(venueId);

        if(venue==null){
            throw new IllegalArgumentException("Venue not found");
        }

        VenueImage image = venueImageDAO.findImageByIdAndVenue(imageId, venueId);

        if(image== null){
            throw new IllegalArgumentException("Image not found for this venue");
        }

        venueImageDAO.setPrimaryImage(venueId, imageId);
    }
}
