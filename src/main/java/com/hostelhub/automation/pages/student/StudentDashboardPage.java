package com.hostelhub.automation.pages.student;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Student Portal Dashboard (/student).
 * XPath references: frontend/src/pages/DashboardPage.tsx (isStudent branch)
 */
public class StudentDashboardPage extends BasePage {

    public static final String PATH = "/student";

    public static final By PORTAL_LABEL = By.xpath("//p[normalize-space()='Student Resident Portal']");
    public static final By WELCOME_HEADING = By.xpath("//h1[starts-with(normalize-space(.), 'Welcome,')]");

    public static final By ALLOCATED_ROOM_CARD = By.xpath("//a[@href='/student/admissions' and .//span[normalize-space()='Allocated Room']]");
    public static final By MY_ENQUIRIES_CARD = By.xpath("//a[@href='/student/enquiries' and .//span[normalize-space()='My Enquiries']]");
    public static final By PENDING_OFFERS_CARD = By.xpath("//a[@href='/student/enquiries' and .//span[normalize-space()='Pending Offers']]");
    public static final By ID_VERIFICATION_CARD = By.xpath("//a[@href='/student/admissions' and .//span[normalize-space()='ID Verification']]");

    public static final By QUICK_SEARCH_ROOMS = By.xpath("//a[@href='/rooms' and .//h3[normalize-space()='Search Rooms']]");
    public static final By QUICK_EXPLORE_HOSTELS = By.xpath("//a[@href='/hostels' and .//h3[normalize-space()='Explore Hostels']]");
    public static final By QUICK_MY_ENQUIRIES = By.xpath("//a[@href='/student/enquiries' and .//h3[normalize-space()='My Enquiries']]");
    public static final By QUICK_MY_ADMISSIONS = By.xpath("//a[@href='/student/admissions' and .//h3[normalize-space()='My Admission & Room']]");

    public StudentDashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PORTAL_LABEL, 10)
                && actions.isDisplayed(WELCOME_HEADING);
    }

    public String getWelcomeHeading() {
        return actions.getText(WELCOME_HEADING, "Student dashboard welcome heading");
    }

    public boolean areMetricCardsVisible() {
        return actions.isDisplayed(ALLOCATED_ROOM_CARD)
                && actions.isDisplayed(MY_ENQUIRIES_CARD)
                && actions.isDisplayed(PENDING_OFFERS_CARD)
                && actions.isDisplayed(ID_VERIFICATION_CARD);
    }

    @Step("Open My Enquiries from Student Dashboard")
    public void openMyEnquiries() {
        actions.click(QUICK_MY_ENQUIRIES, "Student Quick Action: My Enquiries");
    }

    @Step("Open My Admission & Room from Student Dashboard")
    public void openMyAdmissions() {
        actions.click(QUICK_MY_ADMISSIONS, "Student Quick Action: My Admission & Room");
    }

    @Step("Open Search Rooms from Student Dashboard")
    public void openSearchRooms() {
        actions.click(QUICK_SEARCH_ROOMS, "Student Quick Action: Search Rooms");
    }

    @Step("Open Explore Hostels from Student Dashboard")
    public void openExploreHostels() {
        actions.click(QUICK_EXPLORE_HOSTELS, "Student Quick Action: Explore Hostels");
    }
}

