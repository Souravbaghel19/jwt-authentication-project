package com.example.controller;

import com.example.dto.BudgetRequest;
import com.example.entity.Budget;
import com.example.service.BudgetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public ResponseEntity<Budget> setBudget(@RequestBody BudgetRequest request) {
        return ResponseEntity.ok(budgetService.setBudget(request));
    }

    @GetMapping
    public ResponseEntity<Budget> getBudget(@RequestParam Integer userId, @RequestParam String month) {
        return ResponseEntity.ok(budgetService.getBudget(userId, month));
    }
}