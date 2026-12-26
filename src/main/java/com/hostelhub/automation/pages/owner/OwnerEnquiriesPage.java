package com.hostelhub.automation.pages.owner;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Owner & Warden Enquiries management page (/owner/enquiries, /warden/enquiries).
 * XPath references: frontend/src/pages/OwnerEnquiriesPage.tsx
 */
public class OwnerEnquiriesPage extends BasePage {

    public static final String OWNER_PATH = "/owner/enquiries";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Student Enquiries & Admissions']");
    public static final By REFRESH_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Refresh']");
    public static final By SEARCH_INPUT = By.xpath("//input[@type='search' and contains(@placeholder, 'Search reference')]");
    public static final By ROOM_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter by room']");
    public static final By STATUS_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter by status']");
    public static final By SORT_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Sort enquiries']");

    public OwnerEnquiriesPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Owner Enquiries page (/owner/enquiries)")
    public OwnerEnquiriesPage open() {
        openPath(OWNER_PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(SEARCH_INPUT)
                && actions.isDisplayed(ROOM_FILTER)
                && actions.isDisplayed(STATUS_FILTER);
    }

    @Step("Refresh owner enquiries")
    public void refresh() {
        actions.click(REFRESH_BUTTON, "Owner Enquiries Refresh button");
    }
}

