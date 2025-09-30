package com.example.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Category;
import com.example.entity.Transaction;
import com.example.entity.TransactionType;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    List<Transaction> findByUserIdAndTypeAndDateBetween(Integer userId, TransactionType type, Date startDate, Date endDate);
    List<Transaction> findByUserIdAndCategory(Integer userId, Category category);
	
}
