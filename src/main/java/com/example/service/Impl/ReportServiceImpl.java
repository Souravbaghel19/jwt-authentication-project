package com.example.service.Impl;

import com.example.dto.ReportRequest;
import com.example.entity.Category;
import com.example.entity.Transaction;
import com.example.entity.TransactionType;
import com.example.repository.TransactionRepository;
import com.example.service.ReportService;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    private final TransactionRepository transactionRepository;

    public ReportServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Map<String, Double> getFinancialSummary(ReportRequest request) {
        Map<String, Double> summary = new HashMap<>();
        Date startDate = null, endDate = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            startDate = sdf.parse(request.getStartDate());
            endDate = sdf.parse(request.getEndDate());
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format");
        }

        List<Transaction> incomes = transactionRepository.findByUserIdAndTypeAndDateBetween(
                request.getUserId(), TransactionType.INCOME, startDate, endDate);
        List<Transaction> expenses = transactionRepository.findByUserIdAndTypeAndDateBetween(
                request.getUserId(), TransactionType.EXPENSE, startDate, endDate);

        summary.put("totalIncome", incomes.stream().mapToDouble(Transaction::getAmount).sum());
        summary.put("totalExpenses", expenses.stream().mapToDouble(Transaction::getAmount).sum());
        summary.put("savings", summary.get("totalIncome") - summary.get("totalExpenses"));

        return summary;
    }

    public Map<String, Double> getCategoryBreakdown(Integer userId) {
        Map<String, Double> breakdown = new HashMap<>();
        for (Category category : Category.values()) {
            List<Transaction> transactions = transactionRepository.findByUserIdAndCategory(userId, category);
            breakdown.put(category.name(), transactions.stream().mapToDouble(Transaction::getAmount).sum());
        }
        return breakdown;
    }
}