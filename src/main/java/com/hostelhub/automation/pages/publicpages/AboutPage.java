package com.hostelhub.automation.pages.publicpages;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * About HostelHub page (/about).
 * XPath references: frontend/src/pages/AboutPage.tsx
 */
public class AboutPage extends BasePage {

    public static final String PATH = "/about";

    public static final By MISSION_CARD = By.xpath("//h3[normalize-space()='Our Mission']");
    public static final By VISION_CARD = By.xpath("//h3[normalize-space()='Our Vision']");
    public static final By VALUES_CARD = By.xpath("//h3[normalize-space()='Our Values']");

    public AboutPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open About page (/about)")
    public AboutPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(MISSION_CARD);
        return this;
    }

    public boolean isLoaded() {
        waitUtils.waitForPresence(MISSION_CARD);
        actions.scrollIntoView(MISSION_CARD);
        return actions.isDisplayedWithWait(MISSION_CARD, 10)
                && actions.isDisplayedWithWait(VISION_CARD, 5)
                && actions.isDisplayedWithWait(VALUES_CARD, 5);
    }
}

