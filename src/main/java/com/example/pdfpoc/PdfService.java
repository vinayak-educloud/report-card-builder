package com.example.pdfpoc;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class PdfService {

    private static final Logger logger = LoggerFactory.getLogger(PdfService.class);

    @Value("${server.port:8080}")
    private int serverPort;

    private Playwright playwright;
    private Browser browser;

    private synchronized Browser getBrowser() {
        if (playwright == null) {
            logger.info("Initializing Playwright Chromium instance...");
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(true)
                    .setArgs(java.util.List.of(
                            "--no-sandbox",
                            "--disable-setuid-sandbox",
                            "--disable-dev-shm-usage",
                            "--disable-gpu"
                    )));
            logger.info("Playwright Chromium browser initialized successfully.");
        }
        return browser;
    }

    public byte[] generatePdfFromUrl(String previewUrl) {
        Browser b = getBrowser();
        BrowserContext context = b.newContext(new Browser.NewContextOptions()
                .setViewportSize(1240, 1754)
                .setDeviceScaleFactor(1.0));

        Page page = context.newPage();
        try {
            page.navigate(previewUrl, new Page.NavigateOptions().setWaitUntil(WaitUntilState.NETWORKIDLE));

            // Wait for fonts & charts readiness signal window.reportReady
            try {
                page.waitForFunction("() => window.reportReady === true || typeof window.reportReady === 'undefined'", null,
                        new Page.WaitForFunctionOptions().setTimeout(20000));
            } catch (Exception e) {
                logger.warn("Wait for window.reportReady timed out: {}", e.getMessage());
            }

            page.waitForTimeout(300);

            return page.pdf(new Page.PdfOptions()
                    .setFormat("A4")
                    .setPrintBackground(true)
                    .setPreferCSSPageSize(true)
                    .setMargin(new com.microsoft.playwright.options.Margin()
                            .setTop("0")
                            .setBottom("0")
                            .setLeft("0")
                            .setRight("0")));
        } finally {
            page.close();
            context.close();
        }
    }

    public byte[] generatePdfFromHtml(String htmlContent) {
        Browser b = getBrowser();
        BrowserContext context = b.newContext(new Browser.NewContextOptions()
                .setViewportSize(1240, 1754)
                .setDeviceScaleFactor(1.0));

        Page page = context.newPage();
        try {
            page.setContent(htmlContent, new Page.SetContentOptions().setWaitUntil(WaitUntilState.NETWORKIDLE));

            // Wait for document.fonts.ready
            try {
                page.evaluate("async () => { if (document.fonts && document.fonts.ready) { await document.fonts.ready; } }");
            } catch (Exception e) {
                // ignore
            }

            // Wait for window.reportReady
            try {
                page.waitForFunction("() => window.reportReady === true || typeof window.reportReady === 'undefined'", null,
                        new Page.WaitForFunctionOptions().setTimeout(15000));
            } catch (Exception e) {
                logger.warn("Wait for window.reportReady timed out: {}", e.getMessage());
            }

            return page.pdf(new Page.PdfOptions()
                    .setFormat("A4")
                    .setPrintBackground(true)
                    .setPreferCSSPageSize(true)
                    .setMargin(new com.microsoft.playwright.options.Margin()
                            .setTop("0")
                            .setBottom("0")
                            .setLeft("0")
                            .setRight("0")));
        } finally {
            page.close();
            context.close();
        }
    }

    public String generatePdfToFile(String htmlContent, String filename) {
        try {
            byte[] pdfBytes = generatePdfFromHtml(htmlContent);
            Path uploadsDir = Paths.get("uploads");
            if (!Files.exists(uploadsDir)) {
                Files.createDirectories(uploadsDir);
            }
            Path filePath = uploadsDir.resolve(filename);
            Files.write(filePath, pdfBytes);
            return filePath.toAbsolutePath().toString();
        } catch (Exception e) {
            logger.error("Failed to write PDF file: {}", e.getMessage(), e);
            throw new RuntimeException("PDF file generation failed: " + e.getMessage(), e);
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
