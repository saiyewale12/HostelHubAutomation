package com.hostelhub.automation.driver;

import com.hostelhub.automation.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Thread-safe WebDriver factory & lifecycle manager powered by Selenium Manager.
 * Supports Chrome, Edge, and Firefox with headless mode for CI execution.
 */
public final class DriverManager {

    private static final Logger LOG = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized for current thread. Call initDriver() first.");
        }
        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER_THREAD_LOCAL.get() != null;
    }

    public static WebDriver initDriver() {
        return initDriver(ConfigReader.getBrowser(), ConfigReader.isHeadless());
    }

    public static WebDriver initDriver(String browser, boolean headless) {
        if (DRIVER_THREAD_LOCAL.get() != null) {
            return DRIVER_THREAD_LOCAL.get();
        }

        String normalizedBrowser = browser == null ? "chrome" : browser.trim().toLowerCase();
        LOG.info("Initializing WebDriver -> browser={}, headless={}", normalizedBrowser, headless);

        WebDriver driver = switch (normalizedBrowser) {
            case "edge", "msedge" -> createEdgeDriver(headless);
            case "firefox", "ff" -> createFirefoxDriver(headless);
            case "chrome" -> createChromeDriver(headless);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Supported values: chrome, edge, firefox."
            );
        };

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getPageLoadTimeoutSeconds()));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(ConfigReader.getScriptTimeoutSeconds()));
        // Keep implicit wait at 0 so explicit WebDriverWait behaves predictably
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);

        if (!headless && ConfigReader.shouldMaximize()) {
            driver.manage().window().maximize();
        }

        DRIVER_THREAD_LOCAL.set(driver);
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver != null) {
            try {
                LOG.info("Quitting WebDriver for thread {}", Thread.currentThread().getName());
                driver.quit();
            } catch (Exception ex) {
                LOG.warn("Error while quitting WebDriver: {}", ex.getMessage());
            } finally {
                DRIVER_THREAD_LOCAL.remove();
            }
        }
    }

    private static WebDriver createChromeDriver(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        options.addArguments(
                "--disable-notifications",
                "--disable-popup-blocking",
                "--disable-dev-shm-usage",
                "--no-sandbox",
                "--remote-allow-origins=*"
        );
        return new ChromeDriver(options);
    }

    private static WebDriver createEdgeDriver(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        options.addArguments(
                "--disable-notifications",
                "--disable-popup-blocking",
                "--disable-dev-shm-usage"
        );
        return new EdgeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless", "--width=1920", "--height=1080");
        }
        return new FirefoxDriver(options);
    }
}

