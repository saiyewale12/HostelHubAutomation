package com.hostelhub.automation.pages.auth;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Super Admin dedicated login page (/superadmin when unauthenticated).
 * XPath references: frontend/src/pages/AdminLoginPage.tsx
 */
public class AdminLoginPage extends BasePage {

    public static final String PATH = "/superadmin";

    public static final By PAGE_HEADING = By.xpath("//h2[normalize-space()='Super-admin login']");
    public static final By EMAIL_INPUT = By.xpath("//input[@id='admin-email']");
    public static final By PASSWORD_INPUT = By.xpath("//input[@id='admin-password']");
    public static final By SUBMIT_BUTTON = By.xpath("//button[@type='submit' and normalize-space()='Sign in to Super Admin']");
    public static final By USER_LOGIN_LINK = By.xpath("//a[@href='/login' and normalize-space()='Go to user login']");
    public static final By BACK_HOME_LINK = By.xpath("//a[@href='/' and contains(normalize-space(.), 'Back to HostelHub')]");
    public static final By ERROR_ALERT = By.xpath("//div[@role='alert']");

    public AdminLoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Super Admin Login page (/superadmin)")
    public AdminLoginPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(EMAIL_INPUT)
                && actions.isDisplayed(PASSWORD_INPUT);
    }

    @Step("Login as Super Admin: {email}")
    public void loginAsSuperAdmin(String email, String password) {
        actions.type(EMAIL_INPUT, email, "Super Admin email input");
        actions.type(PASSWORD_INPUT, password, "Super Admin password input");
        actions.click(SUBMIT_BUTTON, "Sign in to Super Admin button");
    }
}

