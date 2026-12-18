package com.example.pdfpoc;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class ReportData {
    private String title;
    private String companyName;
    private String language;
    private String reportPeriod;
    private String generatedDate;
    private String imageUrl;
    private List<KpiItem> kpis;
    private List<FinancialRow> financialSummary;
    private List<DepartmentRow> departmentPerformance;
    private Map<String, String> aiContent;

    // Default Constructor with default sample data
    public ReportData() {
        this.title = "Annual Business Performance Report";
        this.companyName = "ABC Technologies Ltd.";
        this.language = "en";
        this.reportPeriod = "FY 2025 - 2026";
        this.generatedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));
        this.imageUrl = "/images/report-image.png";

        this.kpis = List.of(
            new KpiItem("Total Revenue", "₹10,40,000", "+15.4%", "vs previous year", true, "trending_up"),
            new KpiItem("Total Expenses", "₹5,65,000", "-4.2%", "vs previous year", true, "trending_down"),
            new KpiItem("Net Profit", "₹4,75,000", "+18.0%", "vs previous year", true, "payments"),
            new KpiItem("Growth Rate", "24.5%", "+3.1%", "quarter-over-quarter", true, "insights")
        );

        this.financialSummary = List.of(
            new FinancialRow("January", 120000, 80000, 40000),
            new FinancialRow("February", 150000, 95000, 55000),
            new FinancialRow("March", 180000, 100000, 80000),
            new FinancialRow("April", 160000, 90000, 70000),
            new FinancialRow("May", 200000, 110000, 90000),
            new FinancialRow("June", 230000, 90000, 140000)
        );

        this.departmentPerformance = List.of(
            new DepartmentRow("Sales", 200000, 220000, 110.0, 45, 5, 10),
            new DepartmentRow("Marketing", 150000, 145000, 96.6, 30, 8, 12),
            new DepartmentRow("Operations", 180000, 190000, 105.5, 50, 4, 6),
            new DepartmentRow("Finance", 120000, 120000, 100.0, 25, 2, 3)
        );
    }

    public static ReportData fromRequest(ReportRequest req, Map<String, String> aiContent) {
        ReportData data = new ReportData();
        if (req != null) {
            if (req.getTitle() != null && !req.getTitle().isEmpty()) data.setTitle(req.getTitle());
            if (req.getCompanyName() != null && !req.getCompanyName().isEmpty()) data.setCompanyName(req.getCompanyName());
            if (req.getLanguage() != null && !req.getLanguage().isEmpty()) data.setLanguage(req.getLanguage());
            if (req.getReportPeriod() != null && !req.getReportPeriod().isEmpty()) data.setReportPeriod(req.getReportPeriod());
            if (req.getImageUrl() != null && !req.getImageUrl().isEmpty()) data.setImageUrl(req.getImageUrl());
            if (req.getKpis() != null && !req.getKpis().isEmpty()) data.setKpis(req.getKpis());
            if (req.getFinancialSummary() != null && !req.getFinancialSummary().isEmpty()) data.setFinancialSummary(req.getFinancialSummary());
            if (req.getDepartmentPerformance() != null && !req.getDepartmentPerformance().isEmpty()) data.setDepartmentPerformance(req.getDepartmentPerformance());
        }
        data.setAiContent(aiContent);
        return data;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getReportPeriod() { return reportPeriod; }
    public void setReportPeriod(String reportPeriod) { this.reportPeriod = reportPeriod; }

    public String getGeneratedDate() { return generatedDate; }
    public void setGeneratedDate(String generatedDate) { this.generatedDate = generatedDate; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public List<KpiItem> getKpis() { return kpis; }
    public void setKpis(List<KpiItem> kpis) { this.kpis = kpis; }

    public List<FinancialRow> getFinancialSummary() { return financialSummary; }
    public void setFinancialSummary(List<FinancialRow> financialSummary) { this.financialSummary = financialSummary; }

    public List<DepartmentRow> getDepartmentPerformance() { return departmentPerformance; }
    public void setDepartmentPerformance(List<DepartmentRow> departmentPerformance) { this.departmentPerformance = departmentPerformance; }

    public Map<String, String> getAiContent() { return aiContent; }
    public void setAiContent(Map<String, String> aiContent) { this.aiContent = aiContent; }
}
