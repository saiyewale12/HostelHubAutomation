package com.hostelhub.automation.pages.admin;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Super Admin Owner Onboarding Requests Queue (/superadmin/owner-applications).
 * XPath references: frontend/src/pages/SuperAdminOwnerApplicationsPage.tsx
 */
public class AdminOwnerApplicationsPage extends BasePage {

    public static final String PATH = "/superadmin/owner-applications";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Owner onboarding requests']");
    public static final By FILTER_GROUP = By.xpath("//div[@aria-label='Filter requests']");
    public static final By REFRESH_QUEUE_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Refresh queue']");
    public static final By REQUESTS_LIST = By.xpath("//aside[@aria-label='Owner requests']");
    public static final By DECISION_NOTE_TEXTAREA = By.xpath("//textarea[@id='decision-note']");
    public static final By APPROVE_AND_ONBOARD_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Approve & onboard']");
    public static final By STATUS_NOTICE = By.xpath("//p[@role='status']");

    public AdminOwnerApplicationsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Owner Onboarding Requests queue (/superadmin/owner-applications)")
    public AdminOwnerApplicationsPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(FILTER_GROUP)
                && actions.isDisplayed(REQUESTS_LIST);
    }

    @Step("Filter owner requests by tab: {label}")
    public AdminOwnerApplicationsPage selectFilter(String label) {
        By filterBtn = By.xpath("//div[@aria-label='Filter requests']//button[normalize-space()='" + label + "']");
        actions.click(filterBtn, "Owner requests filter: " + label);
        return this;
    }

    @Step("Approve owner onboarding application for property '{propertyName}'")
    public void approveApplicationByPropertyName(String propertyName, String decisionNote) {
        selectFilter("All");
        actions.pauseNavigation();
        By cardBtn = By.xpath("//aside[@aria-label='Owner requests']//button[contains(normalize-space(.), '" + propertyName + "')]");
        actions.click(cardBtn, "Owner application card: " + propertyName);
        actions.type(DECISION_NOTE_TEXTAREA, decisionNote, "Decision note textarea");
        actions.click(APPROVE_AND_ONBOARD_BUTTON, "Approve & onboard button");
        waitUtils.waitForVisible(STATUS_NOTICE);
        actions.pauseNavigation();
    }
}

