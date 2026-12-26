package com.hostelhub.automation.utils;

import com.hostelhub.automation.config.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Safe, Allure-step-annotated Selenium action wrappers.
 * Includes a dedicated helper for HostelHub's React CustomSelect listbox component.
 */
public class ElementActions {

    private static final Logger LOG = LoggerFactory.getLogger(ElementActions.class);
    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    @Step("Click element: {description}")
    public void click(By locator, String description) {
        LOG.info("Clicking: {} [{}]", description, locator);
        WebElement element = waitUtils.waitForClickable(locator);
        scrollIntoView(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException ex) {
            LOG.warn("Click intercepted on '{}'; retrying via JS", description);
            scrollIntoView(element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
        pauseAction();
    }

    @Step("Type '{text}' into {description}")
    public void type(By locator, String text, String description) {
        LOG.info("Typing into: {} [{}]", description, locator);
        WebElement element = waitUtils.waitForVisible(locator);
        scrollIntoView(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException ex) {
            LOG.warn("Type focus click intercepted on '{}'; focusing via JS", description);
            scrollIntoView(element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].focus(); arguments[0].click();", element);
        }
        element.clear();
        // React controlled inputs sometimes retain characters after clear(); ensure empty
        String current = element.getDomProperty("value");
        if (current != null && !current.isEmpty()) {
            element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        }
        element.sendKeys(text);
        pauseAction();
    }

    @Step("Upload file into {description}")
    public void uploadFile(By fileInputLocator, String absoluteFilePath, String description) {
        LOG.info("Uploading file '{}' to {}", absoluteFilePath, description);
        WebElement input = waitUtils.waitForPresence(fileInputLocator);
        input.sendKeys(absoluteFilePath);
        pause(ConfigReader.getActionDelayMs() * 2);
    }

    @Step("Get text of {description}")
    public String getText(By locator, String description) {
        String text = waitUtils.waitForVisible(locator).getText().trim();
        LOG.info("Read text from {}: '{}'", description, text);
        return text;
    }

    public String getAttribute(By locator, String attributeName) {
        return waitUtils.waitForPresence(locator).getDomAttribute(attributeName);
    }

    public boolean isDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty() && elements.getFirst().isDisplayed();
    }

    public boolean isDisplayedWithWait(By locator, int timeoutSeconds) {
        return waitUtils.isVisibleQuickly(locator, timeoutSeconds);
    }

    public int count(By locator) {
        return driver.findElements(locator).size();
    }

    @Step("Select native option '{visibleText}' in {description}")
    public void selectNativeByVisibleText(By selectLocator, String visibleText, String description) {
        LOG.info("Selecting native dropdown option '{}' in {}", visibleText, description);
        WebElement el = waitUtils.waitForVisible(selectLocator);
        new Select(el).selectByVisibleText(visibleText);
        pauseAction();
    }

    /**
     * Selects an option from HostelHub's custom button/listbox dropdown (CustomSelect.tsx).
     * XPath structure from CustomSelect.tsx:
     *   - Trigger button: //button[@aria-haspopup='listbox' and @aria-label='...']
     *   - Option item:    //div[@role='listbox']//div[@role='option'][contains(normalize-space(.), '...')]
     */
    @Step("Select '{optionLabel}' from custom dropdown: {description}")
    public void selectCustomDropdownOption(By triggerLocator, String optionLabel, String description) {
        LOG.info("Opening custom dropdown '{}' to select '{}'", description, optionLabel);
        WebElement trigger = waitUtils.waitForClickable(triggerLocator);
        scrollIntoView(trigger);
        try {
            trigger.click();
        } catch (ElementClickInterceptedException ex) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", trigger);
        }

        String escaped = escapeXPathLiteral(optionLabel);
        By optionLocator = By.xpath(
                "//div[@role='listbox']//div[@role='option'][contains(normalize-space(.), " + escaped + ")]"
        );
        WebElement option = waitUtils.waitForClickable(optionLocator);
        scrollIntoView(option);
        try {
            option.click();
        } catch (ElementClickInterceptedException ex) {
            LOG.warn("Dropdown option click intercepted on '{}'; retrying via JS", optionLabel);
            scrollIntoView(option);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
        }
        pauseAction();
    }

    public void scrollIntoView(By locator) {
        scrollIntoView(waitUtils.waitForPresence(locator));
    }

    public void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element
        );
    }

    public void jsClick(By locator, String description) {
        LOG.info("JS-clicking: {} [{}]", description, locator);
        WebElement element = waitUtils.waitForPresence(locator);
        scrollIntoView(element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        pauseAction();
    }

    public void pauseAction() {
        pause(ConfigReader.getActionDelayMs());
    }

    public void pauseNavigation() {
        pause(ConfigReader.getNavigationDelayMs());
    }

    public static void pause(long millis) {
        if (millis <= 0) {
            return;
        }
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            LOG.warn("Pacing sleep interrupted: {}", ex.getMessage());
        }
    }

    /**
     * Escapes strings safely for XPath text comparisons (handles single and double quotes).
     */
    public static String escapeXPathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        String[] parts = value.split("'");
        StringBuilder sb = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            sb.append("'").append(parts[i]).append("'");
            if (i < parts.length - 1) {
                sb.append(", \"'\", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }
}

