package com.example.pdfpoc;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PdfService {

    @Value("${server.port:8080}")
    private int serverPort;

    private Playwright playwright;
    private Browser browser;

    private synchronized Browser getBrowser() {
        if (playwright == null) {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(true));
        }
        return browser;
    }

    public byte[] generatePdfFromUrl(String previewUrl) {
        Browser b = getBrowser();
        BrowserContext context = b.newContext(new Browser.NewContextOptions()
                .setViewportSize(1240, 1754) // A4 ratio pixel dimensions
                .setDeviceScaleFactor(1.0));

        Page page = context.newPage();
        try {
            // Navigate to HTML rendering endpoint
            page.navigate(previewUrl, new Page.NavigateOptions().setWaitUntil(WaitUntilState.NETWORKIDLE));

            // Wait for charts, fonts, and images to set window.reportReady = true
            page.waitForFunction("() => window.reportReady === true", null,
                    new Page.WaitForFunctionOptions().setTimeout(30000));

            // Extra stability wait
            page.waitForTimeout(500);

            // Generate PDF with A4 landscape/portrait CSS options
            byte[] pdfBytes = page.pdf(new Page.PdfOptions()
                    .setFormat("A4")
                    .setPrintBackground(true)
                    .setPreferCSSPageSize(true)
                    .setMargin(new com.microsoft.playwright.options.Margin()
                            .setTop("0")
                            .setBottom("0")
                            .setLeft("0")
                            .setRight("0")));

            return pdfBytes;
        } finally {
            page.close();
            context.close();
        }
    }

    @PreDestroy
    public synchronized void cleanup() {
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}
