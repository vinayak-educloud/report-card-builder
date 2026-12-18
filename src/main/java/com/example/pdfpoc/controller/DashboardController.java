package com.example.pdfpoc.controller;

import com.example.pdfpoc.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", 1250);
        stats.put("totalTeachers", 85);
        stats.put("totalStandards", 12);
        stats.put("todayAttendancePercent", 94.2);
        stats.put("feeCollectionYearToDate", "₹1,45,00,000");
        stats.put("pendingFees", "₹18,50,000");
        stats.put("documentsGenerated", 3420);

        return ResponseEntity.ok(ApiResponse.success("Dashboard statistics fetched", stats));
    }
}
