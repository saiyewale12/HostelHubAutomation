package com.hostelhub.automation.pages;

import com.hostelhub.automation.config.ConfigReader;
import com.hostelhub.automation.utils.ElementActions;
import com.hostelhub.automation.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

/**
 * Base class for all Page Objects providing shared WebDriver, WaitUtils, and ElementActions.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils waitUtils;
    protected final ElementActions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.actions = new ElementActions(driver);
    }

    @Step("Open path: {path}")
    protected void openPath(String path) {
        String normalizedPath = path.startsWith("/") ? path : "/" + path;
        driver.get(ConfigReader.getBaseUrl() + normalizedPath);
        waitUtils.waitForPageLoad();
        actions.pauseNavigation();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean waitForUrlContains(String fragment) {
        return waitUtils.waitForUrlContains(fragment);
    }
}

