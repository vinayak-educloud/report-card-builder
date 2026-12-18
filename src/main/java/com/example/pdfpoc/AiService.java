package com.example.pdfpoc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Service
public class AiService {

    @Value("${ai.api.key:}")
    private String apiKey;

    @Value("${ai.api.url:https://api.openai.com/v1/chat/completions}")
    private String apiUrl;

    private final HttpClient httpClient;

    public AiService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
        .build();
    }

    public Map<String, String> generateReportContent(ReportRequest request) {
        Map<String, String> aiContent = new HashMap<>();

        if (request != null && Boolean.TRUE.equals(request.getIncludeAI()) && apiKey != null && !apiKey.trim().isEmpty()) {
            try {
                String prompt = buildPrompt(request);
                String apiResponse = callAiApi(prompt);
                aiContent.put("executiveSummary", apiResponse);
                aiContent.put("observations", "AI-Generated Observations based on provided operational metrics.");
                aiContent.put("recommendations", "1. Focus on operational cost optimization in Q3.\n2. Scale sales efforts across high-performing regional nodes.");
                return aiContent;
            } catch (Exception e) {
                // Fallback on failure
            }
        }

        // Default Fallback Content (Works without API Key)
        aiContent.put("executiveSummaryEn",
            "The organization experienced solid revenue expansion over the current reporting period, " +
            "achieving a 18% increase in net profit. Strategic cost-containment measures contributed significantly to profit margins, " +
            "positioning the business favorably for upcoming expansion phases across primary market sectors.");

        aiContent.put("executiveSummaryMr",
            "महाराष्ट्र राज्याचा वार्षिक आर्थिक अहवाल\n" +
            "एकूण उत्पन्न, खर्च आणि नफा यांचे विश्लेषण.\n" +
            "मागील वर्षाच्या तुलनेत यंदा आर्थिक कामगिरीमध्ये सुधारणा झाली आहे. " +
            "प्रगती आणि विकास या मुख्य ध्येयांसह व्यवसाय व्यवस्थापन अधिक बळकट करण्यात आले आहे.");

        aiContent.put("marathiSampleText",
            "महाराष्ट्र | शिक्षण | व्यवस्थापन | प्रगती | विकास | आर्थिक विश्लेषण | कार्यक्षमता | संयुक्त महाराष्ट्राचा विकास");

        aiContent.put("observations",
            "• Revenue peaked in June at ₹2,30,000, driven by aggressive sales expansion.\n" +
            "• Operational expenses remained well within budgeted thresholds throughout the period.\n" +
            "• Sales & Operations completed over 85% of target deliverables on schedule.");

        aiContent.put("recommendations",
            "1. Capitalize on high-margin sales segments to accelerate net profit growth.\n" +
            "2. Streamline departmental operations and reduce pending task backlogs in Finance.\n" +
            "3. Enhance digital reporting infrastructure for real-time Devanagari regional compliance.");

        return aiContent;
    }

    private String buildPrompt(ReportRequest request) {
        return "Generate an executive summary and business insights for report title: " + request.getTitle();
    }

    private String callAiApi(String prompt) throws Exception {
        String jsonPayload = String.format("""
            {
              "model": "gpt-4o-mini",
              "messages": [{"role": "user", "content": "%s"}],
              "max_tokens": 300
            }
            """, prompt.replace("\"", "\\\""));

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            return response.body();
        } else {
            throw new RuntimeException("AI API failed with status: " + response.statusCode());
        }
    }
}
