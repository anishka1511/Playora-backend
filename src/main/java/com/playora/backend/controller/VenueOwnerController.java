package com.playora.backend.controller;

import com.playora.backend.dto.VenueRequest;
import com.playora.backend.entity.Venue;
import com.playora.backend.service.VenueService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/venue-owner/venues")
public class VenueOwnerController {
    private final VenueService venueService;

    public VenueOwnerController(VenueService venueService) {
        this.venueService = venueService;

    }

    @PostMapping
    public ResponseEntity<String> registerVenue(
             @RequestBody VenueRequest request){
        venueService.registerVenue(request);

        return ResponseEntity.ok("Venue Registered Successfully");
    }


    @GetMapping("/my-venues")
    public ResponseEntity<List<Venue>> getMyVenues(){
        List<Venue> venues= venueService.findAllVenues();
        return ResponseEntity.ok(venues);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<String> deleteVenue(@PathVariable Long id){
        venueService.deleteVenueById(id);
        return ResponseEntity.ok("Venue Deleted");
    }
}
