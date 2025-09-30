package com.example.service;

import com.example.dto.ReportRequest;

import java.util.Map;

public interface ReportService {
	Map<String, Double> getFinancialSummary(ReportRequest request);

	Map<String, Double> getCategoryBreakdown(Integer userId);
}