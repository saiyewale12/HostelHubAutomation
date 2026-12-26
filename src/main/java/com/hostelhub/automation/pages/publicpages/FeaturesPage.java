package com.hostelhub.automation.pages.publicpages;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * HostelHub Features page (/features).
 * XPath references: frontend/src/pages/FeaturesPage.tsx
 */
public class FeaturesPage extends BasePage {

    public static final String PATH = "/features";

    public static final By VERIFIED_DISCOVERY_TITLE = By.xpath("//h3[normalize-space()='Verified Hostel Discovery']");
    public static final By LIVE_VACANCIES_TITLE = By.xpath("//h3[normalize-space()='Real-Time Bed Vacancies']");

    public FeaturesPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Features page (/features)")
    public FeaturesPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(VERIFIED_DISCOVERY_TITLE);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(VERIFIED_DISCOVERY_TITLE, 10)
                && actions.isDisplayed(LIVE_VACANCIES_TITLE);
    }
}

