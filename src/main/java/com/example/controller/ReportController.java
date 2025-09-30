package com.example.controller;

import com.example.dto.ReportRequest;
import com.example.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping("/summary")
    public ResponseEntity<Map<String, Double>> getFinancialSummary(@RequestBody ReportRequest request) {
        return ResponseEntity.ok(reportService.getFinancialSummary(request));
    }

    @GetMapping("/category")
    public ResponseEntity<Map<String, Double>> getCategoryBreakdown(@RequestParam Integer userId) {
        return ResponseEntity.ok(reportService.getCategoryBreakdown(userId));
    }
}