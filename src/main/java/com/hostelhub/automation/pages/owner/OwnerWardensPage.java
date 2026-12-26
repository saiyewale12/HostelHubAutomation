package com.hostelhub.automation.pages.owner;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Owner Wardens Management page (/owner/wardens).
 * XPath references: frontend/src/pages/OwnerWardensPage.tsx
 */
public class OwnerWardensPage extends BasePage {

    public static final String PATH = "/owner/wardens";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Hostel Wardens']");
    public static final By ADD_NEW_WARDEN_BUTTON = By.xpath("//button[@type='button' and contains(normalize-space(.), 'Add New Warden')]");
    public static final By APPOINTED_WARDENS_LABEL = By.xpath("//p[normalize-space()='Appointed Wardens']");

    // Create Warden modal
    public static final By MODAL_HEADING = By.xpath("//h3[normalize-space()='Appoint Hostel Warden']");
    public static final By WARDEN_NAME_INPUT = By.xpath("//input[@id='w-name']");
    public static final By WARDEN_EMAIL_INPUT = By.xpath("//input[@id='w-email']");
    public static final By WARDEN_PHONE_INPUT = By.xpath("//input[@id='w-phone']");
    public static final By WARDEN_PASSWORD_INPUT = By.xpath("//input[@id='w-password']");
    public static final By APPOINT_WARDEN_SUBMIT_BUTTON = By.xpath("//form//button[@type='submit' and normalize-space()='Appoint Warden']");

    public OwnerWardensPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Owner Wardens page (/owner/wardens)")
    public OwnerWardensPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(ADD_NEW_WARDEN_BUTTON)
                && actions.isDisplayed(APPOINTED_WARDENS_LABEL);
    }

    @Step("Appoint new hostel warden: {email}")
    public void appointWarden(String name, String email, String phone, String password) {
        actions.click(ADD_NEW_WARDEN_BUTTON, "Add New Warden button");
        waitUtils.waitForVisible(MODAL_HEADING);
        actions.type(WARDEN_NAME_INPUT, name, "Warden Full Name input");
        actions.type(WARDEN_EMAIL_INPUT, email, "Warden Email input");
        actions.type(WARDEN_PHONE_INPUT, phone, "Warden Phone input");
        actions.type(WARDEN_PASSWORD_INPUT, password, "Warden Password input");
        actions.click(APPOINT_WARDEN_SUBMIT_BUTTON, "Appoint Warden submit button");
        waitUtils.waitForInvisible(MODAL_HEADING);
    }
}

