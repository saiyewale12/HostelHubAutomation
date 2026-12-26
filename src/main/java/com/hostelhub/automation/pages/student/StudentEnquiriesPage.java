package com.hostelhub.automation.pages.student;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Student Enquiries Page (/student/enquiries).
 * XPath references: frontend/src/pages/StudentEnquiriesPage.tsx
 */
public class StudentEnquiriesPage extends BasePage {

    public static final String PATH = "/student/enquiries";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='My Accommodation Enquiries']");
    public static final By EXPLORE_ROOMS_LINK = By.xpath("//a[@href='/rooms' and normalize-space()='Explore Rooms']");
    public static final By REFRESH_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Refresh']");
    public static final By SEARCH_INPUT = By.xpath("//input[@type='search' and contains(@placeholder, 'Search by reference')]");
    public static final By STATUS_FILTER_TRIGGER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter enquiries by status']");
    public static final By TOTAL_ENQUIRIES_LABEL = By.xpath("//p[normalize-space()='Total Enquiries']");
    public static final By ACTIVE_DISCUSSIONS_LABEL = By.xpath("//p[normalize-space()='Active Discussions']");
    public static final By CONFIRMED_STAYS_LABEL = By.xpath("//p[normalize-space()='Confirmed Stays']");

    public StudentEnquiriesPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Student Enquiries page (/student/enquiries)")
    public StudentEnquiriesPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(TOTAL_ENQUIRIES_LABEL)
                && actions.isDisplayed(ACTIVE_DISCUSSIONS_LABEL)
                && actions.isDisplayed(CONFIRMED_STAYS_LABEL);
    }

    @Step("Search student enquiries: {query}")
    public StudentEnquiriesPage search(String query) {
        actions.type(SEARCH_INPUT, query, "Student enquiries search input");
        return this;
    }

    @Step("Filter student enquiries by status: {optionLabel}")
    public StudentEnquiriesPage filterByStatus(String optionLabel) {
        actions.selectCustomDropdownOption(STATUS_FILTER_TRIGGER, optionLabel, "Student enquiry status filter");
        return this;
    }

    @Step("Click Refresh on Student Enquiries")
    public void refresh() {
        actions.click(REFRESH_BUTTON, "Student Enquiries Refresh button");
    }
}

