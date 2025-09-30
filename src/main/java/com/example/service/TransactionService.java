package com.example.service;

import com.example.dto.TransactionRequest;
import com.example.entity.Transaction;

import java.util.List;

public interface TransactionService {
	Transaction addTransaction(Integer userId, TransactionRequest request);

	Transaction updateTransaction(Integer id, TransactionRequest request);

	void deleteTransaction(Integer id);

	List<Transaction> getTransactions(Integer userId);

	List<Transaction> getTransactionsByCategory(Integer userId, String category);
}