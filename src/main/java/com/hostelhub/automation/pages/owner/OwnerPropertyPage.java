package com.hostelhub.automation.pages.owner;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Owner Property Profile page (/owner/property).
 * XPath references: frontend/src/pages/OwnerPropertyPage.tsx
 */
public class OwnerPropertyPage extends BasePage {

    public static final String PATH = "/owner/property";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='My Hostel Profile']");
    public static final By VIEW_PUBLIC_LISTING_LINK = By.xpath("//a[contains(normalize-space(.), 'View Public Listing')]");
    public static final By HOSTEL_NAME_INPUT = By.xpath("//input[@id='hostel-name']");
    public static final By HOSTEL_TYPE_SELECT = By.xpath("//select[@id='hostel-type']");
    public static final By HOSTEL_EMAIL_INPUT = By.xpath("//input[@id='hostel-email']");
    public static final By HOSTEL_PHONE_INPUT = By.xpath("//input[@id='hostel-phone']");
    public static final By HOSTEL_ADDRESS_INPUT = By.xpath("//input[@id='hostel-address']");
    public static final By HOSTEL_DESCRIPTION_TEXTAREA = By.xpath("//textarea[@id='hostel-description']");
    public static final By HOSTEL_IMAGE_URL_INPUT = By.xpath("//input[@id='hostel-image-url']");

    public OwnerPropertyPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Owner Property Profile page (/owner/property)")
    public OwnerPropertyPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(HOSTEL_NAME_INPUT)
                && actions.isDisplayed(HOSTEL_ADDRESS_INPUT);
    }
}

