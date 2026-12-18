# Spring Boot Playwright HTML-to-PDF POC

A complete, high-performance local POC demonstrating professional corporate HTML-to-PDF generation using **Java 17**, **Spring Boot 3.4.x**, **Thymeleaf**, **Chart.js 4.x**, and **Playwright for Java** (Chromium headless engine).

---

## Key Features

- **Multi-Page Corporate PDF Report**: 4-page layout optimized for A4 portrait printing.
- **Page 1**: Modern cover design with corporate branding, metadata, and high-res image.
- **Page 2**: Executive summary section, 4 rounded KPI cards (Revenue, Expenses, Net Profit, Growth), and **Marathi Devanagari regional content**.
- **Page 3**: Interactive Chart.js 4.x graphs (Monthly Revenue Bar Chart & Department Task Stacked Bar Chart).
- **Page 4**: Professional CSS financial summary and department performance tables with AI observations and recommendations.
- **Full Devanagari & Marathi Text Support**: Embedded `Noto Sans` and `Noto Sans Devanagari` fonts with full support for conjuncts, matras, and complex glyph shaping (Selectable vector text in PDF, no image conversion).
- **Chart & Asset Readiness Mechanism**: `window.reportReady` trigger ensures all fonts, images, and charts are fully rendered before Playwright captures the PDF.
- **AI Integration with Fallback**: Configurable AI service that generates insights when an API key is provided, while seamlessly falling back to pre-built content without requiring any external credentials.

---

## Existing Environment Requirements

- **Operating System**: Windows 10 (64-bit)
- **Java Home**: `C:\Program Files\Amazon Corretto\jdk17.0.14_7` (Java 17)
- **Maven Home**: `D:\apache-maven-3.8.5`
- **Port**: `8080`

---

## Project Structure

```text
D:\poc\
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/example/pdfpoc/
        │       ├── PdfPocApplication.java
        │       ├── ReportController.java
        │       ├── PdfService.java
        │       ├── AiService.java
        │       ├── ReportData.java
        │       ├── ReportRequest.java
        │       ├── KpiItem.java
        │       ├── FinancialRow.java
        │       └── DepartmentRow.java
        └── resources/
            ├── application.properties
            ├── templates/
            │   └── report.html
            └── static/
                ├── css/
                │   └── report.css
                ├── js/
                │   └── charts.js
                ├── fonts/
                │   ├── NotoSans-Regular.ttf
                │   ├── NotoSansDevanagari-Regular.ttf
                │   └── NotoSansDevanagari-Bold.ttf
                └── images/
                    └── report-image.png
```

---

## Windows 10 Execution Guide

### 1. Open Windows Command Prompt (CMD)

```cmd
cd D:\poc
```

### 2. Build the Project

```cmd
"D:\apache-maven-3.8.5\bin\mvn" clean install
```

### 3. Run the Spring Boot Application

```cmd
"D:\apache-maven-3.8.5\bin\mvn" spring-boot:run
```

*Note: On first run, Playwright will automatically download its lightweight headless Chromium browser binary if it is not already cached locally.*

---

## Testing & APIs

The application runs locally at `http://localhost:8080`.

### 1. Preview HTML Report in Browser

Open your browser and navigate to:

```text
http://localhost:8080/api/report/preview
```

### 2. Direct PDF Download via GET

Open your browser or enter in address bar:

```text
http://localhost:8080/api/report/pdf
```

### 3. Generate Custom PDF via POST JSON API

Use cURL or Postman to trigger PDF generation:

#### **cURL Command (Windows CMD):**

```cmd
curl -X POST http://localhost:8080/api/report/pdf -H "Content-Type: application/json" -d "{\"title\":\"Q1 Financial & Operational Report\",\"companyName\":\"Apex Technologies\",\"reportPeriod\":\"2026\",\"includeAI\":false,\"includeImage\":true,\"kpis\":[{\"label\":\"Total Revenue\",\"value\":\"₹15,00,000\",\"change\":\"+12%\",\"comparison\":\"vs previous quarter\",\"isPositive\":true},{\"label\":\"Total Expenses\",\"value\":\"₹8,00,000\",\"change\":\"-5%\",\"comparison\":\"vs previous quarter\",\"isPositive\":true},{\"label\":\"Net Profit\",\"value\":\"₹7,00,000\",\"change\":\"+18%\",\"comparison\":\"vs previous quarter\",\"isPositive\":true},{\"label\":\"Growth Rate\",\"value\":\"28.5%\",\"change\":\"+4%\",\"comparison\":\"year-over-year\",\"isPositive\":true}]}" --output report.pdf
```

#### **Sample JSON Request Body:**

```json
{
  "title": "Annual Business Performance Report",
  "companyName": "ABC Technologies Ltd.",
  "language": "en",
  "reportPeriod": "FY 2025 - 2026",
  "includeAI": false,
  "includeImage": true,
  "imageUrl": "/images/report-image.png",
  "kpis": [
    {
      "label": "Total Revenue",
      "value": "₹10,40,000",
      "change": "+15.4%",
      "comparison": "vs previous year",
      "isPositive": true
    },
    {
      "label": "Total Expenses",
      "value": "₹5,65,000",
      "change": "-4.2%",
      "comparison": "vs previous year",
      "isPositive": true
    },
    {
      "label": "Net Profit",
      "value": "₹4,75,000",
      "change": "+18.0%",
      "comparison": "vs previous year",
      "isPositive": true
    },
    {
      "label": "Growth Rate",
      "value": "24.5%",
      "change": "+3.1%",
      "comparison": "quarter-over-quarter",
      "isPositive": true
    }
  ]
}
```

---

## AI Configuration (Optional)

To enable live AI generation, set environment variables prior to running the app:

```cmd
set AI_API_KEY=your_openai_api_key_here
set AI_API_URL=https://api.openai.com/v1/chat/completions
"D:\apache-maven-3.8.5\bin\mvn" spring-boot:run
```

If no `AI_API_KEY` is provided, the application automatically uses high-quality sample fallback content in both English and Marathi.
