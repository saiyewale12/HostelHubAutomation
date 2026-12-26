package com.hostelhub.automation.pages.admin;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Super Admin Room Listing Approvals page (/superadmin/rooms).
 * XPath references: frontend/src/pages/AdminRoomsPage.tsx
 */
public class AdminRoomsPage extends BasePage {

    public static final String PATH = "/superadmin/rooms";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Room Listing Approvals']");
    public static final By PENDING_TAB_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Pending Submissions']");
    public static final By ALL_ROOMS_TAB_BUTTON = By.xpath("//button[@type='button' and normalize-space()='All Rooms']");
    public static final By REFRESH_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Refresh']");

    public AdminRoomsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Admin Room Listing Approvals (/superadmin/rooms)")
    public AdminRoomsPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(PENDING_TAB_BUTTON)
                && actions.isDisplayed(ALL_ROOMS_TAB_BUTTON);
    }

    @Step("Switch Room Approvals tab to 'All Rooms'")
    public void showAllRooms() {
        actions.click(ALL_ROOMS_TAB_BUTTON, "All Rooms tab button");
    }

    @Step("Switch Room Approvals tab to 'Pending Submissions'")
    public void showPendingSubmissions() {
        actions.click(PENDING_TAB_BUTTON, "Pending Submissions tab button");
    }
}

