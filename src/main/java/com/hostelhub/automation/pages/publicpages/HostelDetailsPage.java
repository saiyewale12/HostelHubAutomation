package com.hostelhub.automation.pages.publicpages;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Hostel Details page (/hostels/:id).
 * XPath references: frontend/src/pages/HostelDetailsPage.tsx
 */
public class HostelDetailsPage extends BasePage {

    public static final By BREADCRUMB = By.xpath("//nav[@aria-label='Breadcrumb']");
    public static final By BACK_TO_HOSTELS_LINK = By.xpath("//a[@href='/hostels' and contains(normalize-space(.), 'Back to Hostels')]");
    public static final By HOSTEL_HEADING = By.xpath("//main//h1");
    public static final By VERIFIED_BADGE = By.xpath("//div[contains(normalize-space(.), 'Verified Property')]");
    public static final By VIEW_AVAILABLE_ROOMS_LINK = By.xpath("//a[@href='#rooms-section']");
    public static final By ROOMS_SECTION = By.xpath("//section[@id='rooms-section']");
    public static final By ROOM_CARDS = By.xpath("//section[@id='rooms-section']//article");
    public static final By VIEW_ROOM_DETAILS_LINKS = By.xpath("//section[@id='rooms-section']//article//a[contains(normalize-space(.), 'View Room Details')]");
    public static final By ENQUIRE_NOW_BUTTONS = By.xpath("//section[@id='rooms-section']//article//button[contains(normalize-space(.), 'Enquire Now')]");

    public HostelDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(HOSTEL_HEADING, 10)
                && actions.isDisplayed(ROOMS_SECTION);
    }

    public String getHostelName() {
        return actions.getText(HOSTEL_HEADING, "Hostel details heading");
    }

    public int getRoomCardCount() {
        return actions.count(ROOM_CARDS);
    }

    @Step("Open first room details from Hostel Details page")
    public void openFirstRoomDetails() {
        actions.click(VIEW_ROOM_DETAILS_LINKS, "First room View Room Details link");
    }

    @Step("Click 'Back to Hostels'")
    public void backToHostels() {
        actions.click(BACK_TO_HOSTELS_LINK, "Back to Hostels link");
    }
}

