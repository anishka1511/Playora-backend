package com.playora.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/player")
public class TestController {

    @GetMapping("/com/playora/backend/test")
    public String test() {
        return "Player access successful!";
    }
}