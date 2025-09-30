package com.example.service.Impl;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.repository.UserRepository;
import com.example.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) {
                try {
                    return userRepository.findByEmail(username)
                            .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
                } catch (Exception e) {
                    throw new UsernameNotFoundException("Error loading user: " + e.getMessage());
                }
            }
        };
    }
}