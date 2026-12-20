package com.playora.backend.controller;

import com.playora.backend.dto.RegisterRequest;
import com.playora.backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequest request) {

        userService.registerUser(
                request.getName(),
                request.getEmail(),
                request.getRole(),
                request.getPassword(),
                request.getPhone()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Registration successful");
    }
}
