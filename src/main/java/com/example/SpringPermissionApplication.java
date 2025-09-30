package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.Transactional;

import com.example.entity.Role;
import com.example.entity.User;
import com.example.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class SpringPermissionApplication {

    private final UserRepository userRepository;

    public SpringPermissionApplication(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringPermissionApplication.class, args);
    }

    @Bean
    @Transactional
    public ApplicationRunner runner() {
        return args -> {
            try {
                User adminAccount = userRepository.findByRole(Role.ADMIN).orElse(null);
                if (adminAccount == null) {
                    User user = new User();
                    user.setEmail("Sourav@gmail.com");
                    user.setFirstName("admin");
                    user.setLastName("admin");
                    user.setRole(Role.ADMIN);
                    user.setPassword(new BCryptPasswordEncoder().encode("admin"));
                    userRepository.save(user);
                    System.out.println("Admin user created successfully.");
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to create admin: " + e.getMessage());
            }
        };
    }
}