package com.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Budget;

public interface BudgetRepository extends JpaRepository<Budget, Integer> {
    Optional<Budget> findByUserIdAndMonth(Integer userId, String month);
}
