package com.playora.backend.controller;

import com.playora.backend.entity.Venue;
import com.playora.backend.service.VenueService;
import jakarta.persistence.GeneratedValue;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private final VenueService venueService;

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    @GetMapping()
    public ResponseEntity<List<Venue>> getVenuesByCity(){
        List<Venue> venues= venueService.findAllVenues();
        return ResponseEntity.ok(venues);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venue> getVenueById(@PathVariable Long id){
        Venue venue= venueService.findVenueById(id);
        return ResponseEntity.ok(venue);
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<Venue>> getVenuesByCity(@PathVariable String city){
        List<Venue> venues= venueService.findAllVenuesByCity(city);
        return ResponseEntity.ok(venues);
    }

}
