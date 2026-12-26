package com.hostelhub.automation.pages.publicpages;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Available Rooms & Live Vacancies discovery page (/rooms).
 * XPath references: frontend/src/pages/AvailableRoomsPage.tsx
 */
public class AvailableRoomsPage extends BasePage {

    public static final String PATH = "/rooms";

    public static final By HERO_HEADING = By.xpath("//section[contains(@class,'hostel-discovery-hero')]//h1");
    public static final By SEARCH_INPUT = By.xpath("//input[@aria-label='Search available rooms']");
    public static final By SEARCH_BUTTON = By.xpath("//button[@type='button' and contains(normalize-space(.), 'Search Rooms')]");

    // CustomSelect filter dropdowns
    public static final By SHARING_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter by sharing type']");
    public static final By MAX_RENT_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter by max rent']");
    public static final By FLOOR_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter by floor']");
    public static final By SORT_FILTER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Sort available rooms']");
    public static final By SAVED_ONLY_LABEL = By.xpath("//label[.//span[normalize-space()='Saved Only']]");
    public static final By RESET_FILTERS_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Reset Filters']");

    public static final By SECTION_HEADING = By.xpath("//section[@id='available-rooms-catalog']//h2[normalize-space()='Available Rooms']");
    public static final By COUNT_BADGE = By.xpath("//section[@id='available-rooms-catalog']//span[contains(@class,'hostel-view-all-link')]");
    public static final By ROOM_CARDS = By.xpath("//section[@id='available-rooms-catalog']//article");
    public static final By ROOM_DETAILS_LINKS = By.xpath("//section[@id='available-rooms-catalog']//article//a[contains(normalize-space(.), 'Room Details')]");
    public static final By ENQUIRE_NOW_BUTTONS = By.xpath("//section[@id='available-rooms-catalog']//article//button[contains(normalize-space(.), 'Enquire Now')]");

    public AvailableRoomsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Available Rooms page (/rooms)")
    public AvailableRoomsPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(HERO_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(HERO_HEADING, 10)
                && actions.isDisplayed(SECTION_HEADING);
    }

    @Step("Search available rooms: {query}")
    public AvailableRoomsPage search(String query) {
        actions.type(SEARCH_INPUT, query, "Available Rooms search input");
        actions.click(SEARCH_BUTTON, "Search Rooms button");
        return this;
    }

    @Step("Filter rooms by sharing type: {optionLabel}")
    public AvailableRoomsPage filterBySharing(String optionLabel) {
        actions.selectCustomDropdownOption(SHARING_FILTER, optionLabel, "Sharing filter dropdown");
        return this;
    }

    @Step("Filter rooms by max rent: {optionLabel}")
    public AvailableRoomsPage filterByMaxRent(String optionLabel) {
        actions.selectCustomDropdownOption(MAX_RENT_FILTER, optionLabel, "Max Rent filter dropdown");
        return this;
    }

    @Step("Filter rooms by floor: {optionLabel}")
    public AvailableRoomsPage filterByFloor(String optionLabel) {
        actions.selectCustomDropdownOption(FLOOR_FILTER, optionLabel, "Floor filter dropdown");
        return this;
    }

    @Step("Sort rooms by: {optionLabel}")
    public AvailableRoomsPage sortBy(String optionLabel) {
        actions.selectCustomDropdownOption(SORT_FILTER, optionLabel, "Sort rooms dropdown");
        return this;
    }

    @Step("Reset all room filters")
    public AvailableRoomsPage resetFilters() {
        if (actions.isDisplayedWithWait(RESET_FILTERS_BUTTON, 4)) {
            actions.click(RESET_FILTERS_BUTTON, "Reset Filters button");
        }
        return this;
    }

    public int getRoomCardCount() {
        return actions.count(ROOM_CARDS);
    }

    public String getCountBadgeText() {
        return actions.getText(COUNT_BADGE, "Available rooms count badge");
    }

    @Step("Open first room details page")
    public void openFirstRoomDetails() {
        actions.click(ROOM_DETAILS_LINKS, "First Room Details link");
    }

    @Step("Click 'Enquire Now' on first available room")
    public void clickFirstEnquireNow() {
        actions.click(ENQUIRE_NOW_BUTTONS, "First room Enquire Now button");
    }
}

