package com.playora.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/venue-owner")
public class VenueOwnerTestController {

    @GetMapping("/test")
    public String test() {
        return "Venue owner access successful!";
    }
}