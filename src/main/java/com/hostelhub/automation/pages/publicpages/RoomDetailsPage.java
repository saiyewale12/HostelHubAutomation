package com.hostelhub.automation.pages.publicpages;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Individual Room Details page (/rooms/:id).
 * XPath references: frontend/src/pages/RoomDetailsPage.tsx
 */
public class RoomDetailsPage extends BasePage {

    public static final By BREADCRUMB = By.xpath("//nav[@aria-label='Breadcrumb']");
    public static final By ROOM_HEADING = By.xpath("//main//h1");
    public static final By SHARE_BUTTON = By.xpath("//button[@title='Share Room Link']");
    public static final By ENQUIRE_FOR_ADMISSION_BUTTON = By.xpath("//button[contains(normalize-space(.), 'Enquire for Admission')]");
    public static final By KEY_SPECS_HEADING = By.xpath("//h2[normalize-space()='Key Room Specifications']");
    public static final By FINANCIAL_TERMS_HEADING = By.xpath("//h2[contains(normalize-space(.), 'Financial Terms')]");
    public static final By AMENITIES_HEADING = By.xpath("//h2[contains(normalize-space(.), 'Room Amenities')]");
    public static final By VIEW_ENTIRE_HOSTEL_LINK = By.xpath("//a[contains(normalize-space(.), 'View Entire Hostel')]");

    public RoomDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(ROOM_HEADING, 10)
                && actions.isDisplayed(KEY_SPECS_HEADING);
    }

    public String getRoomHeadingText() {
        return actions.getText(ROOM_HEADING, "Room details heading");
    }

    @Step("Click 'Enquire for Admission' button")
    public void clickEnquireForAdmission() {
        actions.click(ENQUIRE_FOR_ADMISSION_BUTTON, "Enquire for Admission button");
    }

    @Step("Click 'View Entire Hostel' link")
    public void clickViewEntireHostel() {
        actions.click(VIEW_ENTIRE_HOSTEL_LINK, "View Entire Hostel link");
    }
}

