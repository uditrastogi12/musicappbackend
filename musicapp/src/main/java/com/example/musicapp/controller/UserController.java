package com.example.musicapp.controller;

import com.example.musicapp.model.User;
import com.example.musicapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) { this.service = service; }

    @GetMapping("/me")
    public ResponseEntity<User> profile(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(service.getProfile(username));
    }
}
