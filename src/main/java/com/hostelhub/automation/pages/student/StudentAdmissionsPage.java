package com.hostelhub.automation.pages.student;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Student Admissions Page (/student/admissions).
 * XPath references: frontend/src/pages/StudentAdmissionsPage.tsx
 */
public class StudentAdmissionsPage extends BasePage {

    public static final String PATH = "/student/admissions";

    public static final By PAGE_HEADING = By.xpath("//h1[contains(normalize-space(.), 'My Admissions')]");
    public static final By EMPTY_STATE_HEADING = By.xpath("//h2[normalize-space()='No Confirmed Admissions Yet']");
    public static final By EXPLORE_AVAILABLE_ROOMS_LINK = By.xpath("//a[@href='/rooms' and normalize-space()='Explore Available Rooms']");
    public static final By CHECK_MY_ENQUIRIES_LINK = By.xpath("//a[@href='/student/enquiries' and normalize-space()='Check My Enquiries']");
    public static final By ACTIVE_TENANCY_BADGE = By.xpath("//span[contains(normalize-space(.), 'Confirmed & Active Tenancy')]");

    public StudentAdmissionsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Student Admissions page (/student/admissions)")
    public StudentAdmissionsPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10);
    }

    public boolean hasActiveAdmissionOrEmptyState() {
        return actions.isDisplayedWithWait(ACTIVE_TENANCY_BADGE, 3)
                || actions.isDisplayedWithWait(EMPTY_STATE_HEADING, 5);
    }
}

