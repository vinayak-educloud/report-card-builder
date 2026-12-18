# Complete Java Spring Boot School ERP PDF Product

A high-performance, multi-threaded **Java 17 & Spring Boot 3.4.x** backend microservice for School ERP PDF generation, document management, and report card publishing using **Playwright for Java** (Chromium headless engine).

---

## 🚀 Key Advantages Over Single-Threaded Node.js

- **Native Multithreading & High Throughput**: Built with Spring `@EnableAsync` and `ThreadPoolTaskExecutor` (8 core / 32 max worker threads, 500 queue capacity) for handling concurrent PDF generation requests without blocking HTTP workers.
- **Thread-Safe Playwright Browser Pool**: Context-isolated Chromium browser context pool that isolates page lifecycles, handles concurrent rendering safely, and automatically cleans up contexts upon completion.
- **Complete Endpoint Parity**: Fully compatible REST API layer supporting single document generation, server-side data gathering, bulk report card generation, class ID card A4 sheets, document locking, and record history tracking.
- **Full Devanagari & Marathi Text Support**: Embedded `Noto Sans` and `Noto Sans Devanagari` fonts with full support for conjuncts, matras, and complex glyph shaping (vector selectable text in PDF).
- **Readiness Signal Mechanism**: Waits for `window.reportReady = true` and `document.fonts.ready` before rendering PDF bytes, ensuring Chart.js graphics and fonts compile completely.

---

## 🛠️ Environment Requirements

- **Java**: Amazon Corretto JDK 17 (`C:\Program Files\Amazon Corretto\jdk17.0.14_7`)
- **Maven**: Apache Maven 3.8.5 (`D:\apache-maven-3.8.5`)
- **Port**: `8080`

---

## 📂 Complete Project Structure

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
        │       ├── DepartmentRow.java
        │       ├── config/
        │       │   └── AsyncConfig.java
        │       ├── dto/
        │       │   ├── ApiResponse.java
        │       │   ├── StudentDto.java
        │       │   ├── PdfGenerationRecordDto.java
        │       │   └── BulkGenerateRequest.java
        │       └── service/
        │           └── PdfGenerationService.java
        └── resources/
            ├── application.properties
            ├── templates/
            │   ├── report.html
            │   ├── report-card-cbse.html
            │   └── id-card-sheet.html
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

## 🏃 Commands to Build & Run

```cmd
cd D:\poc
"D:\apache-maven-3.8.5\bin\mvn" clean package -DskipTests
"D:\apache-maven-3.8.5\bin\mvn" spring-boot:run
```

---

## 📡 REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/pdf-generation/generate-single` | Generate single PDF from client HTML/payload |
| `POST` | `/api/pdf-generation/generate-single-server` | Generate single Report Card / Certificate server-side |
| `POST` | `/api/pdf-generation/bulk/generate-by-provider` | Async bulk report card PDF generation |
| `POST` | `/api/pdf-generation/id-cards/bulk` | Bulk A4 sheet ID card grid generation |
| `GET`  | `/api/pdf-generation/organization/documents` | Fetch all document generation history |
| `GET`  | `/api/pdf-generation/type/{type}` | Filter documents by type (`REPORT_CARD`, `ID_CARD`, `LC`) |
| `POST` | `/api/pdf-generation/toggle-lock` | Toggle lock status on PDF document |
| `DELETE` | `/api/pdf-generation/{id}` | Delete single PDF record |
| `POST` | `/api/pdf-generation/bulk-delete` | Delete multiple PDF records |
| `POST` | `/api/report/pdf` | Corporate 4-page Executive Report with Chart.js & Marathi Devanagari |
| `GET`  | `/api/report/preview` | HTML Live Browser Preview |
