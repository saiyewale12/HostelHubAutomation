package com.hostelhub.automation.pages.owner;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Owner & Warden Dashboard (/owner or /warden).
 * XPath references: frontend/src/pages/DashboardPage.tsx (owner/warden branch)
 */
public class OwnerDashboardPage extends BasePage {

    public static final String OWNER_PATH = "/owner";
    public static final String WARDEN_PATH = "/warden";

    public static final By WORKSPACE_LABEL = By.xpath("//p[contains(normalize-space(.), 'Operations Workspace')]");
    public static final By WELCOME_HEADING = By.xpath("//h1[starts-with(normalize-space(.), 'Welcome,')]");
    public static final By QUICK_MANAGE_ROOMS = By.xpath("//a[normalize-space()='Manage Rooms & Vacancies']");
    public static final By QUICK_TENANT_ENQUIRIES = By.xpath("//a[normalize-space()='Tenant Enquiries & Proposals']");
    public static final By QUICK_OCCUPANTS = By.xpath("//a[normalize-space()='Room Occupants & ID Proofs']");
    public static final By ROOMS_METRIC_CARD = By.xpath("//a[.//p[normalize-space()='Rooms in your workspace']]");
    public static final By BEDS_METRIC_CARD = By.xpath("//a[.//p[normalize-space()='Available beds in your hostel']]");

    public OwnerDashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(WORKSPACE_LABEL, 10)
                && actions.isDisplayed(WELCOME_HEADING);
    }

    public String getWorkspaceLabel() {
        return actions.getText(WORKSPACE_LABEL, "Operations workspace label");
    }

    @Step("Open Rooms & Vacancies from Owner/Warden dashboard")
    public void openRooms() {
        actions.click(QUICK_MANAGE_ROOMS, "Manage Rooms & Vacancies link");
    }

    @Step("Open Tenant Enquiries from Owner/Warden dashboard")
    public void openEnquiries() {
        actions.click(QUICK_TENANT_ENQUIRIES, "Tenant Enquiries & Proposals link");
    }

    @Step("Open Occupants from Owner/Warden dashboard")
    public void openOccupants() {
        actions.click(QUICK_OCCUPANTS, "Room Occupants & ID Proofs link");
    }
}

