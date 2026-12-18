package com.example.pdfpoc;

import java.util.List;

public class ReportRequest {
    private String title;
    private String companyName;
    private String language;
    private String reportPeriod;
    private Boolean includeAI;
    private Boolean includeImage;
    private String imageUrl;

    private List<KpiItem> kpis;
    private List<FinancialRow> financialSummary;
    private List<DepartmentRow> departmentPerformance;

    public ReportRequest() {}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getReportPeriod() {
        return reportPeriod;
    }

    public void setReportPeriod(String reportPeriod) {
        this.reportPeriod = reportPeriod;
    }

    public Boolean getIncludeAI() {
        return includeAI;
    }

    public void setIncludeAI(Boolean includeAI) {
        this.includeAI = includeAI;
    }

    public Boolean getIncludeImage() {
        return includeImage;
    }

    public void setIncludeImage(Boolean includeImage) {
        this.includeImage = includeImage;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<KpiItem> getKpis() {
        return kpis;
    }

    public void setKpis(List<KpiItem> kpis) {
        this.kpis = kpis;
    }

    public List<FinancialRow> getFinancialSummary() {
        return financialSummary;
    }

    public void setFinancialSummary(List<FinancialRow> financialSummary) {
        this.financialSummary = financialSummary;
    }

    public List<DepartmentRow> getDepartmentPerformance() {
        return departmentPerformance;
    }

    public void setDepartmentPerformance(List<DepartmentRow> departmentPerformance) {
        this.departmentPerformance = departmentPerformance;
    }
}
