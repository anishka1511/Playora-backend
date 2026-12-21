package com.playora.backend.controller;

import com.playora.backend.dto.LoginRequest;
import com.playora.backend.dto.LoginResponse;
import com.playora.backend.dto.RegisterRequest;
import com.playora.backend.entity.User;
import com.playora.backend.security.JwtService;
import com.playora.backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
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



    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        User user = userService.authenticateUser(
                request.getEmail(),
                request.getPassword()
        );

        String token = jwtService.generateToken(user);

        List<String> roles = user.getRoles()
                .stream()
                .map(role -> role.getRoleName())
                .toList();

        LoginResponse response = new LoginResponse(
                token,
                user.getEmail(),
                roles
        );

        return ResponseEntity.ok(response);
    }

}
