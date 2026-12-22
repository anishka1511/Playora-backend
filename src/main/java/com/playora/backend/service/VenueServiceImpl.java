package com.playora.backend.service;

import com.playora.backend.dao.UserDAO;
import com.playora.backend.dao.VenueDAO;
import com.playora.backend.dao.VenueImageDAO;
import com.playora.backend.dto.VenueRequest;
import com.playora.backend.entity.User;
import com.playora.backend.entity.Venue;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VenueServiceImpl implements VenueService {
    private  final VenueDAO venueDAO;
    private final VenueImageDAO venueImageDAO;
    private final UserDAO userDAO;

    public VenueServiceImpl(VenueDAO venueDAO, VenueImageDAO venueImageDAO, UserDAO userDAO) {
        this.venueDAO = venueDAO;
        this.venueImageDAO = venueImageDAO;
        this.userDAO = userDAO;
    }


    @Override
    @Transactional
    public void registerVenue(VenueRequest request) {
        String email= SecurityContextHolder.getContext().getAuthentication().getName();

        List <User> users= userDAO.findByEmail(email);

        if(users.isEmpty()){
            throw new IllegalArgumentException("User not found");

        }
        User owner= users.getFirst();

        Venue venue= new Venue(
                owner,
                request.getName(),
                request.getDescription(),
                request.getAddress(),
                request.getCity(),
                request.getEmail(),
                request.getPhone(),
                request.getState(),
                request.getPincode()

        );
        venueDAO.addVenue(venue);
    }

    @Override
    public Venue findVenueById(Long id) {
       Venue venue= venueDAO.findVenueById(id);

       if(venue==null){
           throw new IllegalArgumentException("Venue not found");
       }
       return venue;
    }

    @Override
    public List<Venue> findVenueByOwner(Long ownerId) {
        return venueDAO.findVenueByOwner(ownerId);
    }

    @Override
    public List<Venue> findAllVenues() {
        return venueDAO.findAllVenues();
    }

    @Override
    public List<Venue> findAllVenuesByCity(String city) {
       return  venueDAO.findAllVenuesByCity(city);
    }

    @Override
    @Transactional
    public void deleteVenueById(Long id) {
        Venue venue= venueDAO.findVenueById(id);

        if(venue==null){
            throw new IllegalArgumentException("Venue not found");
        }

        venueDAO.deleteVenueById(id);

    }
}
