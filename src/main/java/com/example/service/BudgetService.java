package com.example.service;

import com.example.dto.BudgetRequest;
import com.example.entity.Budget;

public interface BudgetService {
	Budget setBudget(BudgetRequest request);

	Budget getBudget(Integer userId, String month);

	void checkBudgetAlert(Integer userId, Double expense);

}