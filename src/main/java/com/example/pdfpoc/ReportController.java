package com.example.pdfpoc;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Controller
@RequestMapping("/api/report")
public class ReportController {

    private final PdfService pdfService;
    private final AiService aiService;
    private final ObjectMapper objectMapper;

    @Value("${server.port:8080}")
    private int serverPort;

    // In-memory store for active preview sessions
    private final Map<String, ReportData> dataStore = new ConcurrentHashMap<>();

    public ReportController(PdfService pdfService, AiService aiService, ObjectMapper objectMapper) {
        this.pdfService = pdfService;
        this.aiService = aiService;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/preview")
    public String previewReport(@RequestParam(name = "sessionId", required = false) String sessionId, Model model) {
        ReportData reportData = null;
        if (sessionId != null && dataStore.containsKey(sessionId)) {
            reportData = dataStore.get(sessionId);
        }

        if (reportData == null) {
            Map<String, String> defaultAiContent = aiService.generateReportContent(null);
            reportData = ReportData.fromRequest(null, defaultAiContent);
        }

        populateModel(model, reportData);
        return "report";
    }

    @PostMapping(value = "/pdf", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<byte[]> generatePdfFromPost(@RequestBody(required = false) ReportRequest request) {
        if (request == null) {
            request = new ReportRequest();
        }

        Map<String, String> aiContent = aiService.generateReportContent(request);
        ReportData reportData = ReportData.fromRequest(request, aiContent);

        String sessionId = "session_" + System.currentTimeMillis();
        dataStore.put(sessionId, reportData);

        try {
            String previewUrl = "http://localhost:" + serverPort + "/api/report/preview?sessionId=" + sessionId;
            byte[] pdfBytes = pdfService.generatePdfFromUrl(previewUrl);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "business_report.pdf");
            headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);
        } finally {
            dataStore.remove(sessionId);
        }
    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generatePdfFromGet() {
        return generatePdfFromPost(new ReportRequest());
    }

    private void populateModel(Model model, ReportData reportData) {
        model.addAttribute("report", reportData);
        try {
            // Convert chart datasets to JSON strings for charts.js
            List<String> months = reportData.getFinancialSummary().stream().map(FinancialRow::getMonth).toList();
            List<Double> revenues = reportData.getFinancialSummary().stream().map(FinancialRow::getRevenue).toList();

            List<String> deptNames = reportData.getDepartmentPerformance().stream().map(DepartmentRow::getDepartment).toList();
            List<Integer> completed = reportData.getDepartmentPerformance().stream().map(DepartmentRow::getCompleted).toList();
            List<Integer> pending = reportData.getDepartmentPerformance().stream().map(DepartmentRow::getPending).toList();
            List<Integer> inProgress = reportData.getDepartmentPerformance().stream().map(DepartmentRow::getInProgress).toList();

            model.addAttribute("chartMonthsJson", objectMapper.writeValueAsString(months));
            model.addAttribute("chartRevenueJson", objectMapper.writeValueAsString(revenues));
            model.addAttribute("chartDeptCategoriesJson", objectMapper.writeValueAsString(deptNames));
            model.addAttribute("chartCompletedJson", objectMapper.writeValueAsString(completed));
            model.addAttribute("chartPendingJson", objectMapper.writeValueAsString(pending));
            model.addAttribute("chartInProgressJson", objectMapper.writeValueAsString(inProgress));
        } catch (Exception e) {
            model.addAttribute("chartMonthsJson", "[]");
            model.addAttribute("chartRevenueJson", "[]");
            model.addAttribute("chartDeptCategoriesJson", "[]");
            model.addAttribute("chartCompletedJson", "[]");
            model.addAttribute("chartPendingJson", "[]");
            model.addAttribute("chartInProgressJson", "[]");
        }
    }
}
