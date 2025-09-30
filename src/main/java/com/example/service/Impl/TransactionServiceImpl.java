package com.example.service.Impl;

import com.example.dto.TransactionRequest;
import com.example.entity.Category;
import com.example.entity.Transaction;
import com.example.entity.TransactionType;
import com.example.repository.TransactionRepository;
import com.example.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public Transaction addTransaction(Integer userId, TransactionRequest request) {
        Transaction transaction = new Transaction();
        transaction.setUserId(userId);
        transaction.setAmount(request.getAmount());
        transaction.setType(TransactionType.valueOf(request.getType().toUpperCase()));
        transaction.setCategory(Category.valueOf(request.getCategory().toUpperCase()));
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            transaction.setDate(sdf.parse(request.getDate()));
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format");
        }
        transaction.setDescription(request.getDescription());
        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction updateTransaction(Integer id, TransactionRequest request) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transaction.setAmount(request.getAmount());
        transaction.setType(TransactionType.valueOf(request.getType().toUpperCase()));
        transaction.setCategory(Category.valueOf(request.getCategory().toUpperCase()));
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            transaction.setDate(sdf.parse(request.getDate()));
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format");
        }
        transaction.setDescription(request.getDescription());
        return transactionRepository.save(transaction);
    }

    @Transactional
    public void deleteTransaction(Integer id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transactionRepository.delete(transaction);
    }

    public List<Transaction> getTransactions(Integer userId) {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsByCategory(Integer userId, String category) {
        return transactionRepository.findByUserIdAndCategory(userId, Category.valueOf(category.toUpperCase()));
    }
}