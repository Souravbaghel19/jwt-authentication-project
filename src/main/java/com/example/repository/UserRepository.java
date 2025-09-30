package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Role;
import com.example.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
    Optional<User> findByRole(Role role); // findByRole को List में चेंज किया, क्योंकि एक से ज्यादा यूजर्स हो सकते हैं
}