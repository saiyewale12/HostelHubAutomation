package com.hostelhub.automation.pages.publicpages;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * HostelHub Home / Landing Discovery page.
 * XPath references: frontend/src/pages/HomePage.tsx
 */
public class HomePage extends BasePage {

    public static final String PATH = "/";

    // Hero
    public static final By HERO_SECTION = By.xpath("//section[contains(@class,'discovery-hero')]");
    public static final By HERO_HEADING = By.xpath("//section[contains(@class,'discovery-hero')]//h1");
    public static final By EXPLORE_HOSTELS_CTA = By.xpath("//section[contains(@class,'discovery-hero')]//a[@href='#hostel-listings']");
    public static final By EXPLORE_ROOMS_CTA = By.xpath("//section[contains(@class,'discovery-hero')]//a[@href='#available-rooms']");

    // Search form
    public static final By SEARCH_FORM = By.xpath("//div[@id='home-search']//form");
    public static final By SEARCH_INPUT = By.xpath("//input[@aria-label='Search hostels, rooms or location']");
    public static final By CITY_SELECT_TRIGGER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Select city']");
    public static final By STAY_TYPE_SELECT_TRIGGER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Stay type']");
    public static final By SEARCH_SUBMIT_BUTTON = By.xpath("//form[contains(@class,'discovery-search')]//button[@type='submit']");

    // Listings sections
    public static final By HOSTELS_SECTION = By.xpath("//section[@id='hostel-listings']");
    public static final By VIEW_ALL_HOSTELS_LINK = By.xpath("//section[@id='hostel-listings']//a[@href='/hostels']");
    public static final By ROOMS_SECTION = By.xpath("//section[@id='available-rooms']");
    public static final By VIEW_ALL_ROOMS_LINK = By.xpath("//section[@id='available-rooms']//a[@href='/rooms']");
    public static final By ROOM_ENQUIRE_BUTTONS = By.xpath("//section[@id='available-rooms']//button[contains(normalize-space(.), 'Enquire Now')]");
    public static final By ROOM_INFO_LINKS = By.xpath("//section[@id='available-rooms']//a[contains(normalize-space(.), 'Room Info')]");
    public static final By CLEAR_FILTERS_BUTTON = By.xpath("//button[normalize-space()='Clear filters']");

    // Reviews section & modal
    public static final By REVIEWS_HEADING = By.xpath("//h2[normalize-space()='HostelHub Platform Reviews']");
    public static final By WRITE_REVIEW_BUTTON = By.xpath("//button[normalize-space()='Write a Review']");
    public static final By SIGN_IN_TO_REVIEW_LINK = By.xpath("//a[@href='/login' and normalize-space()='Sign in to Review']");
    public static final By REVIEW_MODAL_HEADING = By.xpath("//h2[normalize-space()='Review HostelHub Platform']");
    public static final By REVIEW_FEEDBACK_TEXTAREA = By.xpath("//h2[normalize-space()='Review HostelHub Platform']/ancestor::div[contains(@class,'rounded-2xl')]//textarea");
    public static final By REVIEW_SUBMIT_BUTTON = By.xpath("//button[normalize-space()='Submit Review']");
    public static final By REVIEW_CANCEL_BUTTON = By.xpath("//h2[normalize-space()='Review HostelHub Platform']/ancestor::div[contains(@class,'rounded-2xl')]//button[normalize-space()='Cancel']");

    // Footer newsletter
    public static final By NEWSLETTER_EMAIL_INPUT = By.xpath("//input[@id='newsletter-email']");
    public static final By NEWSLETTER_SUBMIT_BUTTON = By.xpath("//form[contains(@class,'discovery-newsletter')]//button[@type='submit']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Home page (/)")
    public HomePage open() {
        openPath(PATH);
        waitUtils.waitForVisible(HERO_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(HERO_HEADING, 10)
                && actions.isDisplayed(SEARCH_FORM)
                && actions.isDisplayed(REVIEWS_HEADING);
    }

    public String getHeroHeadingText() {
        return actions.getText(HERO_HEADING, "Home hero heading");
    }

    @Step("Search from Home page: query='{query}', city='{city}', stayType='{stayType}'")
    public HomePage search(String query, String city, String stayType) {
        if (query != null) {
            actions.type(SEARCH_INPUT, query, "Home search input");
        }
        if (city != null && !city.isBlank()) {
            actions.selectCustomDropdownOption(CITY_SELECT_TRIGGER, city, "Home city dropdown");
        }
        if (stayType != null && !stayType.isBlank()) {
            actions.selectCustomDropdownOption(STAY_TYPE_SELECT_TRIGGER, stayType, "Home stay type dropdown");
        }
        actions.click(SEARCH_SUBMIT_BUTTON, "Home Search button");
        return this;
    }

    @Step("Click 'View all hostels' link")
    public void clickViewAllHostels() {
        actions.click(VIEW_ALL_HOSTELS_LINK, "View all hostels link");
    }

    @Step("Click 'View all inventory' rooms link")
    public void clickViewAllRooms() {
        actions.click(VIEW_ALL_ROOMS_LINK, "View all rooms inventory link");
    }

    public int getAvailableRoomEnquireButtonCount() {
        return actions.count(ROOM_ENQUIRE_BUTTONS);
    }

    @Step("Click first available room 'Enquire Now' button")
    public void clickFirstRoomEnquireNow() {
        actions.click(ROOM_ENQUIRE_BUTTONS, "First room Enquire Now button");
    }

    @Step("Open Review HostelHub modal")
    public void openReviewModal() {
        actions.click(WRITE_REVIEW_BUTTON, "Write a Review button");
        waitUtils.waitForVisible(REVIEW_MODAL_HEADING);
    }

    public boolean isReviewModalVisible() {
        return actions.isDisplayedWithWait(REVIEW_MODAL_HEADING, 5);
    }

    @Step("Close Review modal via Cancel button")
    public void closeReviewModal() {
        actions.click(REVIEW_CANCEL_BUTTON, "Review modal Cancel button");
    }

    public boolean isClearFiltersVisible() {
        return actions.isDisplayedWithWait(CLEAR_FILTERS_BUTTON, 4);
    }

    @Step("Click 'Clear filters'")
    public void clickClearFilters() {
        actions.click(CLEAR_FILTERS_BUTTON, "Clear filters button");
    }

    public boolean isHostelsSectionDisplayed() {
        return actions.isDisplayed(HOSTELS_SECTION);
    }

    public boolean isRoomsSectionDisplayed() {
        return actions.isDisplayed(ROOMS_SECTION);
    }
}

