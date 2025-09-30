package com.example.controller;

import com.example.entity.User;
import com.example.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final AuthenticationService authenticationService;

    public AdminController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<User>> getAllUsers() {
        // Assuming AuthenticationService has a method to get all users (Admin only)
        return ResponseEntity.ok(authenticationService.getAllUsers()); // Implement this method
    }

    @PutMapping("/users/{id}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")  // Optional: Add role check here too
    public ResponseEntity<Void> deactivateUser(@PathVariable Integer id) {
        authenticationService.deactivateUser(id);
        return ResponseEntity.ok().build();
    }
}