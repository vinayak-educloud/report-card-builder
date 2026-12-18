package com.example.pdfpoc.controller;

import com.example.pdfpoc.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fees")
public class FeeController {

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStudentFees(@PathVariable("studentId") Long studentId) {
        Map<String, Object> data = new HashMap<>();
        data.put("studentId", studentId);
        data.put("totalFee", 45000.0);
        data.put("paidAmount", 30000.0);
        data.put("pendingAmount", 15000.0);
        data.put("status", "PARTIAL");

        data.put("payments", List.of(
                Map.of("receiptNo", "REC-2025-001", "amount", 15000.0, "date", "2025-06-10", "mode", "ONLINE"),
                Map.of("receiptNo", "REC-2025-045", "amount", 15000.0, "date", "2025-11-05", "mode", "CASH")
        ));

        return ResponseEntity.ok(ApiResponse.success("Fee summary fetched", data));
    }

    @PostMapping("/pay")
    public ResponseEntity<ApiResponse<Map<String, Object>>> collectPayment(@RequestBody Map<String, Object> payload) {
        Map<String, Object> receipt = new HashMap<>();
        receipt.put("receiptNo", "REC-" + System.currentTimeMillis());
        receipt.put("status", "SUCCESS");
        receipt.put("amount", payload.getOrDefault("amount", 10000));
        receipt.put("message", "Payment collected and receipt generated");

        return ResponseEntity.ok(ApiResponse.success("Payment successful", receipt));
    }
}
