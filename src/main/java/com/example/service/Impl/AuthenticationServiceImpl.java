package com.example.service.Impl;
import java.util.HashMap;
import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.JwtAuthenticationResponse;
import com.example.dto.RefreshTokenRequest;
import com.example.dto.SignUpRequest;
import com.example.dto.SigninRequest;
import com.example.entity.Role;
import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.AuthenticationService;
import com.example.service.JWTService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JWTService jwtService;

	public AuthenticationServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
			AuthenticationManager authenticationManager, JWTService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}

	@Transactional
	public User signup(SignUpRequest signUpRequest) {
		try {
			User user = new User();
			user.setEmail(signUpRequest.getEmail());
			user.setFirstName(signUpRequest.getFirstName());
			user.setLastName(signUpRequest.getLastName());
			user.setRole(Role.USER);
			user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
			return userRepository.save(user);
		} catch (Exception e) {
			throw new RuntimeException("Failed to signup: " + e.getMessage());
		}
	}

	public JwtAuthenticationResponse signin(SigninRequest signinRequest) {
	    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(signinRequest.getEmail(), signinRequest.getPassword()));
	    User user = userRepository.findByEmail(signinRequest.getEmail())
	            .orElseThrow(() -> new IllegalArgumentException("Invalid Email or Password"));
	    String jwt = jwtService.generateToken(user);
	    String refreshToken = jwtService.generateRefreshToken(new HashMap<>(), user);
	    JwtAuthenticationResponse response = new JwtAuthenticationResponse();
	    response.setToken(jwt);
	    response.setRefreshToken(refreshToken);
	    return response;
	}

	public JwtAuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {
		String userEmail = jwtService.extractUserName(refreshTokenRequest.getToken());
		User user = userRepository.findByEmail(userEmail)
				.orElseThrow(() -> new IllegalArgumentException("Invalid user"));
		if (jwtService.isTokenValid(refreshTokenRequest.getToken(), user)) {
			String jwt = jwtService.generateToken(user);
			JwtAuthenticationResponse response = new JwtAuthenticationResponse();
			response.setToken(jwt);
			response.setRefreshToken(refreshTokenRequest.getToken());
			return response;
		}
		throw new SecurityException("Invalid or expired refresh token");
	}

	// New method implementations
	public List<User> getAllUsers() {
		return userRepository.findAll(); // Returns all users (Admin only, add role check if needed)
	}

	@Transactional
	public void deactivateUser(Integer id) {
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
		user.setActive(false);
		userRepository.save(user);
	}
}