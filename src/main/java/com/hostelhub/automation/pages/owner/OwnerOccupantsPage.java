package com.hostelhub.automation.pages.owner;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Owner & Warden Occupants directory page (/owner/occupants, /warden/occupants).
 * XPath references: frontend/src/pages/OwnerOccupantsPage.tsx
 */
public class OwnerOccupantsPage extends BasePage {

    public static final String OWNER_PATH = "/owner/occupants";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Room Occupants & Residents']");
    public static final By ALLOCATE_ROOMS_LINK = By.xpath("//a[@href='/owner/rooms' and contains(normalize-space(.), 'Allocate / Manage Rooms')]");
    public static final By SEARCH_INPUT = By.xpath("//input[@aria-label='Search occupants']");
    public static final By STATUS_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter by occupancy status']");
    public static final By DEPOSIT_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter by deposit status']");
    public static final By RESET_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Reset']");

    public OwnerOccupantsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Owner Occupants page (/owner/occupants)")
    public OwnerOccupantsPage open() {
        openPath(OWNER_PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(SEARCH_INPUT)
                && actions.isDisplayed(STATUS_FILTER)
                && actions.isDisplayed(DEPOSIT_FILTER);
    }

    @Step("Filter occupants by status: {optionLabel}")
    public OwnerOccupantsPage filterByStatus(String optionLabel) {
        actions.selectCustomDropdownOption(STATUS_FILTER, optionLabel, "Occupancy status filter");
        return this;
    }
}

