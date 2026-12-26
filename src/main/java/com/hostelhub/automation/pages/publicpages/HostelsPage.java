package com.hostelhub.automation.pages.publicpages;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Public Hostels Discovery Directory page (/hostels).
 * XPath references: frontend/src/pages/HostelsPage.tsx
 */
public class HostelsPage extends BasePage {

    public static final String PATH = "/hostels";

    public static final By HERO_HEADING = By.xpath("//section[contains(@class,'hostel-discovery-hero')]//h1");
    public static final By SEARCH_INPUT = By.xpath("//input[@aria-label='Search by hostel name or address']");
    public static final By CLEAR_SEARCH_ICON = By.xpath("//button[@aria-label='Clear search text']");
    public static final By FAVORITES_ONLY_LABEL = By.xpath("//label[.//span[normalize-space()='Favorites only']]");
    public static final By SEARCH_BUTTON = By.xpath("//button[@type='submit' and contains(normalize-space(.), 'Search Hostels')]");
    public static final By CLEAR_BUTTON = By.xpath("//form[contains(@class,'hostels-filter-card')]//button[@type='button' and normalize-space()='Clear']");

    public static final By SECTION_HEADING = By.xpath("//section[@id='featured-hostels']//h2[normalize-space()='Available Hostels']");
    public static final By LISTINGS_COUNT_BADGE = By.xpath("//span[contains(@class,'hostel-view-all-link')]");
    public static final By HOSTEL_CARDS = By.xpath("//div[contains(@class,'hostel-card-grid')]//article");
    public static final By VIEW_DETAILS_LINKS = By.xpath("//div[contains(@class,'hostel-card-grid')]//article//a[contains(normalize-space(.), 'View Details')]");

    public HostelsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Hostels directory (/hostels)")
    public HostelsPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(HERO_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(HERO_HEADING, 10)
                && actions.isDisplayed(SECTION_HEADING);
    }

    @Step("Search hostels by query: {query}")
    public HostelsPage search(String query) {
        actions.type(SEARCH_INPUT, query, "Hostels search input");
        actions.click(SEARCH_BUTTON, "Search Hostels button");
        return this;
    }

    @Step("Clear hostel search filters")
    public HostelsPage clearFilters() {
        if (actions.isDisplayedWithWait(CLEAR_BUTTON, 3)) {
            actions.click(CLEAR_BUTTON, "Clear hostels filters button");
        }
        return this;
    }

    public String getListingsCountText() {
        return actions.getText(LISTINGS_COUNT_BADGE, "Hostels listings count badge");
    }

    public int getHostelCardCount() {
        return actions.count(HOSTEL_CARDS);
    }

    @Step("Open first hostel details page")
    public void openFirstHostelDetails() {
        actions.click(VIEW_DETAILS_LINKS, "First hostel View Details link");
    }
}

