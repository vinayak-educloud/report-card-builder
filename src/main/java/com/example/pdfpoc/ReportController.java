package com.example.pdfpoc;

import com.example.pdfpoc.dto.ApiResponse;
import com.example.pdfpoc.dto.BulkGenerateRequest;
import com.example.pdfpoc.dto.PdfGenerationRecordDto;
import com.example.pdfpoc.dto.StudentDto;
import com.example.pdfpoc.service.PdfGenerationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Controller
@RequestMapping({"/api/report", "/api/pdf-generation"})
public class ReportController {

    private final PdfService pdfService;
    private final AiService aiService;
    private final PdfGenerationService pdfGenerationService;
    private final TemplateEngine templateEngine;
    private final ObjectMapper objectMapper;

    @Value("${server.port:8080}")
    private int serverPort;

    private final Map<String, ReportData> dataStore = new ConcurrentHashMap<>();

    public ReportController(PdfService pdfService, AiService aiService, PdfGenerationService pdfGenerationService, TemplateEngine templateEngine, ObjectMapper objectMapper) {
        this.pdfService = pdfService;
        this.aiService = aiService;
        this.pdfGenerationService = pdfGenerationService;
        this.templateEngine = templateEngine;
        this.objectMapper = objectMapper;
    }

    // HTML Preview Endpoint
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

    // Executive Corporate 4-Page Report PDF Generator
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

    // Generate Single PDF from Client Data
    @PostMapping("/generate-single")
    @ResponseBody
    public ResponseEntity<ApiResponse<PdfGenerationRecordDto>> generateSinglePdf(@RequestBody Map<String, Object> payload) {
        String templateName = (String) payload.getOrDefault("templateName", "report");
        String filename = (String) payload.getOrDefault("filename", "document.pdf");
        String templateType = (String) payload.getOrDefault("templateType", "DOCUMENT");

        Context context = new Context();
        context.setVariables(payload);

        String renderedHtml = templateEngine.process(templateName.replace(".html", ""), context);
        byte[] pdfBytes = pdfService.generatePdfFromHtml(renderedHtml);

        PdfGenerationRecordDto record = new PdfGenerationRecordDto();
        record.setTemplateType(templateType);
        record.setFilename(filename);
        record.setFileSize(pdfBytes.length / 1024 + " KB");
        record.setPublicUrl("http://localhost:" + serverPort + "/uploads/" + filename);

        pdfGenerationService.createRecord(record);
        return ResponseEntity.ok(ApiResponse.success("PDF generated successfully", record));
    }

    // Generate Single PDF Server-Side (Report Card / LC / Certificate)
    @PostMapping("/generate-single-server")
    @ResponseBody
    public ResponseEntity<ApiResponse<PdfGenerationRecordDto>> generateSinglePdfServerSide(@RequestBody Map<String, Object> payload) {
        String templateName = (String) payload.getOrDefault("templateName", "report-card-cbse");
        Long studentId = Long.parseLong(payload.getOrDefault("studentId", "101").toString());
        String templateType = (String) payload.getOrDefault("templateType", "REPORT_CARD");

        Context context = new Context();
        context.setVariable("schoolName", "ABC International Public School");
        context.setVariable("studentName", "Aarav Sharma");
        context.setVariable("rollNo", "101");
        context.setVariable("grNo", "GR-2025-88");
        context.setVariable("standardName", "Class X - A");
        context.setVariable("fatherName", "Rajesh Sharma");
        context.setVariable("attendance", "195 / 210 Days (92.8%)");

        String renderedHtml = templateEngine.process("report-card-cbse", context);
        byte[] pdfBytes = pdfService.generatePdfFromHtml(renderedHtml);

        PdfGenerationRecordDto record = new PdfGenerationRecordDto();
        record.setReferenceId(studentId);
        record.setTemplateType(templateType);
        record.setFilename("report_card_" + studentId + ".pdf");
        record.setFileSize(pdfBytes.length / 1024 + " KB");
        record.setPublicUrl("http://localhost:" + serverPort + "/uploads/report_card_" + studentId + ".pdf");

        pdfGenerationService.createRecord(record);
        return ResponseEntity.ok(ApiResponse.success("Single report card PDF generated successfully", record));
    }

    // Bulk ID Cards A4 Grid Generator
    @PostMapping("/id-cards/bulk")
    @ResponseBody
    public ResponseEntity<ApiResponse<PdfGenerationRecordDto>> generateClassIdCards(@RequestBody Map<String, Object> payload) {
        List<StudentDto> students = List.of(
                new StudentDto(101L, "GR-101", "1", "Aarav", "Sharma", "आरव शर्मा", "Class X", "A"),
                new StudentDto(102L, "GR-102", "2", "Ananya", "Verma", "अनन्या वर्मा", "Class X", "A"),
                new StudentDto(103L, "GR-103", "3", "Rohan", "Patil", "रोहन पाटील", "Class X", "A"),
                new StudentDto(104L, "GR-104", "4", "Sanya", "Deshmukh", "सानिया देशमुख", "Class X", "A")
        );

        Context context = new Context();
        context.setVariable("schoolName", "ABC INTERNATIONAL SCHOOL");
        context.setVariable("students", students);

        String renderedHtml = templateEngine.process("id-card-sheet", context);
        byte[] pdfBytes = pdfService.generatePdfFromHtml(renderedHtml);

        PdfGenerationRecordDto record = new PdfGenerationRecordDto();
        record.setTemplateType("ID_CARD");
        record.setFilename("id_cards_class_x.pdf");
        record.setFileSize(pdfBytes.length / 1024 + " KB");
        record.setPublicUrl("http://localhost:" + serverPort + "/uploads/id_cards_class_x.pdf");

        pdfGenerationService.createRecord(record);
        return ResponseEntity.ok(ApiResponse.success("Generated ID cards sheet successfully", record));
    }

    // Bulk Document Generation by Provider
    @PostMapping("/bulk/generate-by-provider")
    @ResponseBody
    public ResponseEntity<ApiResponse<List<PdfGenerationRecordDto>>> generateBulkByProvider(@RequestBody BulkGenerateRequest request) {
        List<PdfGenerationRecordDto> results = new ArrayList<>();
        List<Long> studentIds = request.getStudentIds() != null ? request.getStudentIds() : List.of(101L, 102L, 103L);

        for (Long sid : studentIds) {
            Context context = new Context();
            context.setVariable("schoolName", "ABC International Public School");
            context.setVariable("studentName", "Student " + sid);
            context.setVariable("rollNo", sid.toString());
            context.setVariable("grNo", "GR-" + sid);
            context.setVariable("standardName", "Class X - A");
            context.setVariable("fatherName", "Parent " + sid);
            context.setVariable("attendance", "200 / 210 Days");

            String renderedHtml = templateEngine.process("report-card-cbse", context);
            byte[] pdfBytes = pdfService.generatePdfFromHtml(renderedHtml);

            PdfGenerationRecordDto record = new PdfGenerationRecordDto();
            record.setReferenceId(sid);
            record.setTemplateType(request.getTemplateType() != null ? request.getTemplateType() : "REPORT_CARD");
            record.setFilename("report_card_" + sid + ".pdf");
            record.setFileSize(pdfBytes.length / 1024 + " KB");
            record.setPublicUrl("http://localhost:" + serverPort + "/uploads/report_card_" + sid + ".pdf");

            pdfGenerationService.createRecord(record);
            results.add(record);
        }

        return ResponseEntity.ok(ApiResponse.success("Bulk PDF generation completed for " + results.size() + " documents", results));
    }

    // Get Document Generation History
    @GetMapping("/organization/documents")
    @ResponseBody
    public ResponseEntity<ApiResponse<List<PdfGenerationRecordDto>>> getOrganizationDocuments() {
        return ResponseEntity.ok(ApiResponse.success("Documents fetched", pdfGenerationService.getAllRecords()));
    }

    // Filter Documents by Template Type
    @GetMapping("/type/{type}")
    @ResponseBody
    public ResponseEntity<ApiResponse<List<PdfGenerationRecordDto>>> getByTemplateType(@PathVariable("type") String type) {
        return ResponseEntity.ok(ApiResponse.success("Documents fetched", pdfGenerationService.getByTemplateType(type)));
    }

    // Toggle Lock PDF Record
    @PostMapping("/toggle-lock")
    @ResponseBody
    public ResponseEntity<ApiResponse<PdfGenerationRecordDto>> toggleLock(@RequestParam("id") String id) {
        PdfGenerationRecordDto updated = pdfGenerationService.toggleLock(id);
        if (updated == null) {
            return ResponseEntity.status(404).body(ApiResponse.error("Record not found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Lock toggled successfully", updated));
    }

    // Delete Single PDF Record
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<ApiResponse<Boolean>> deleteRecord(@PathVariable("id") String id) {
        boolean deleted = pdfGenerationService.deleteRecord(id);
        return ResponseEntity.ok(ApiResponse.success("Delete status", deleted));
    }

    // Delete Bulk PDF Records
    @PostMapping("/bulk-delete")
    @ResponseBody
    public ResponseEntity<ApiResponse<Integer>> deleteBulkRecords(@RequestBody List<String> ids) {
        int count = pdfGenerationService.deleteBulk(ids);
        return ResponseEntity.ok(ApiResponse.success("Deleted " + count + " records", count));
    }

    private void populateModel(Model model, ReportData reportData) {
        model.addAttribute("report", reportData);
        try {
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
