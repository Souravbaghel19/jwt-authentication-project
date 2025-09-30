package com.example.service;

import java.util.List;

import com.example.dto.JwtAuthenticationResponse;
import com.example.dto.RefreshTokenRequest;
import com.example.dto.SignUpRequest;
import com.example.dto.SigninRequest;
import com.example.entity.User;

public interface AuthenticationService {

    User signup(SignUpRequest signUpRequest);

    JwtAuthenticationResponse signin(SigninRequest signinRequest);

    JwtAuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest);

 // New methods for Admin panel
    List<User> getAllUsers(); // Returns all users (Admin only)

    void deactivateUser(Integer id); // Deactivates a user by ID
}
