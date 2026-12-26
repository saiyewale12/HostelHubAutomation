package com.hostelhub.automation.listeners;

import com.hostelhub.automation.config.ConfigReader;
import com.hostelhub.automation.driver.DriverManager;
import com.hostelhub.automation.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Properties;

/**
 * TestNG listener that warms up the hosted Render backend once per suite and
 * enriches Allure reports with screenshots, failure URLs, environment.properties,
 * and categories.json.
 */
public class AllureTestListener implements ITestListener, ISuiteListener {

    private static final Logger LOG = LoggerFactory.getLogger(AllureTestListener.class);
    private static final Path ALLURE_RESULTS_DIR = Path.of("target", "allure-results");
    private static volatile boolean warmupAttempted = false;

    @Override
    public void onStart(ISuite suite) {
        LOG.info("Starting TestNG Suite: {}", suite.getName());
        writeAllureMetadata();
        warmUpHostedBackend();
    }

    private void warmUpHostedBackend() {
        if (!ConfigReader.isRenderWarmupEnabled() || warmupAttempted) {
            return;
        }
        warmupAttempted = true;
        String baseUrl = ConfigReader.getBaseUrl();
        String apiUrl = ConfigReader.getApiBaseUrl() + "/api/discovery/hostels";

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        pingUrl(client, baseUrl, "Vercel Frontend");
        pingUrl(client, apiUrl, "Render Backend API");
    }

    private void pingUrl(HttpClient client, String url, String label) {
        long start = System.currentTimeMillis();
        try {
            LOG.info("Warming up {} -> {}", label, url);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(60))
                    .GET()
                    .build();
            HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());
            LOG.info("{} responded HTTP {} in {} ms", label, response.statusCode(), System.currentTimeMillis() - start);
        } catch (Exception ex) {
            LOG.warn("{} warm-up ping did not complete cleanly ({} ms): {}",
                    label, System.currentTimeMillis() - start, ex.getMessage());
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        LOG.info("START TEST: {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOG.info("PASS TEST: {}", result.getMethod().getMethodName());
        if (ConfigReader.captureScreenshotOnPass() && DriverManager.hasDriver()) {
            ScreenshotUtils.attachScreenshot(
                    DriverManager.getDriver(),
                    "PASS - " + result.getMethod().getMethodName()
            );
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOG.error("FAIL TEST: {} -> {}", result.getMethod().getMethodName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown failure");
        if (ConfigReader.captureScreenshotOnFailure() && DriverManager.hasDriver()) {
            WebDriver driver = DriverManager.getDriver();
            ScreenshotUtils.attachScreenshot(driver, "FAIL - " + result.getMethod().getMethodName());
            try {
                ScreenshotUtils.attachText("Failure URL", driver.getCurrentUrl());
                ScreenshotUtils.attachText("Page Title", driver.getTitle());
            } catch (Exception ignored) {
                // Ignore if browser session is already unresponsive
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOG.warn("SKIP TEST: {} -> {}", result.getMethod().getMethodName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Skipped");
    }

    @Override
    public void onFinish(ISuite suite) {
        LOG.info("Finished TestNG Suite: {}", suite.getName());
        writeAllureMetadata();
    }

    private void writeAllureMetadata() {
        try {
            Files.createDirectories(ALLURE_RESULTS_DIR);

            Properties env = new Properties();
            env.setProperty("Application", "HostelHub");
            env.setProperty("Base.URL", ConfigReader.getBaseUrl());
            env.setProperty("API.URL", ConfigReader.getApiBaseUrl());
            env.setProperty("Browser", ConfigReader.getBrowser());
            env.setProperty("Headless", String.valueOf(ConfigReader.isHeadless()));
            env.setProperty("Java.Version", System.getProperty("java.version"));
            env.setProperty("OS", System.getProperty("os.name"));
            env.setProperty("Suite.Type", "Positive Automation Framework");

            try (var out = Files.newOutputStream(ALLURE_RESULTS_DIR.resolve("environment.properties"))) {
                env.store(out, "HostelHub Automation Environment");
            }

            try (InputStream categories = getClass().getClassLoader().getResourceAsStream("categories.json")) {
                if (categories != null) {
                    Files.copy(categories, ALLURE_RESULTS_DIR.resolve("categories.json"), StandardCopyOption.REPLACE_EXISTING);
                }
            }
        } catch (IOException ex) {
            LOG.warn("Could not write Allure metadata files: {}", ex.getMessage());
        }
    }
}

