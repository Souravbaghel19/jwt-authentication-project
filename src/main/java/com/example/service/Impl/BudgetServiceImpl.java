package com.example.service.Impl;

import com.example.dto.BudgetRequest;
import com.example.entity.Budget;
import com.example.repository.BudgetRepository;
import com.example.service.BudgetService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BudgetServiceImpl implements BudgetService {

    private final BudgetRepository budgetRepository;

    public BudgetServiceImpl(BudgetRepository budgetRepository) {
        this.budgetRepository = budgetRepository;
    }

    @Transactional
    public Budget setBudget(BudgetRequest request) {
        Budget budget = new Budget();
        budget.setUserId(request.getUserId());
        budget.setMonth(request.getMonth());
        budget.setAmount(request.getAmount());
        return budgetRepository.save(budget);
    }

    public Budget getBudget(Integer userId, String month) {
        return budgetRepository.findByUserIdAndMonth(userId, month)
                .orElseThrow(() -> new RuntimeException("Budget not found"));
    }

    @Transactional
    public void checkBudgetAlert(Integer userId, Double expense) {
        Budget budget = getBudget(userId, java.time.LocalDate.now().toString().substring(0, 7)); // Current month
        if (budget.getAmount() < expense && !budget.isAlerted()) {
            budget.setAlerted(true);
            budgetRepository.save(budget);
            // Here you can add notification logic (e.g., email or log)
            System.out.println("Budget exceeded alert for user " + userId);
        }
    }
}
