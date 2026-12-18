package com.example.pdfpoc.controller;

import com.example.pdfpoc.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @GetMapping("/standard/{standardId}")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAttendanceByStandard(@PathVariable("standardId") Long standardId, @RequestParam(name = "date", required = false) String date) {
        Map<String, Object> data = new HashMap<>();
        data.put("standardId", standardId);
        data.put("date", date != null ? date : "2026-03-01");
        data.put("totalStudents", 40);
        data.put("presentCount", 37);
        data.put("absentCount", 3);
        data.put("attendancePercentage", 92.5);

        data.put("records", List.of(
                Map.of("studentId", 101L, "name", "Aarav Sharma", "status", "PRESENT"),
                Map.of("studentId", 102L, "name", "Ananya Verma", "status", "PRESENT"),
                Map.of("studentId", 103L, "name", "Rohan Patil", "status", "ABSENT")
        ));

        return ResponseEntity.ok(ApiResponse.success("Attendance records fetched", data));
    }

    @PostMapping("/submit")
    public ResponseEntity<ApiResponse<String>> submitAttendance(@RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(ApiResponse.success("Attendance submitted successfully", "OK"));
    }
}
