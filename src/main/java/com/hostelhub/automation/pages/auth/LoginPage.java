package com.hostelhub.automation.pages.auth;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Standard User Login page (Student, Owner, Warden).
 * XPath references: frontend/src/pages/LoginPage.tsx
 */
public class LoginPage extends BasePage {

    public static final String PATH = "/login";

    public static final By PAGE_HEADING = By.xpath("//h2[normalize-space()='Sign in to HostelHub']");
    public static final By EMAIL_INPUT = By.xpath("//input[@id='email']");
    public static final By PASSWORD_INPUT = By.xpath("//input[@id='password']");
    public static final By SHOW_PASSWORD_BUTTON = By.xpath("//button[@aria-label='Show password' or @aria-label='Hide password']");
    public static final By SIGN_IN_SUBMIT_BUTTON = By.xpath("//button[@type='submit' and normalize-space()='Sign in']");
    public static final By CREATE_ACCOUNT_LINK = By.xpath("//a[@href='/signup' and normalize-space()='Create an account']");
    public static final By BACK_TO_HOME_LINK = By.xpath("//a[@href='/' and contains(normalize-space(.), 'Back to home')]");
    public static final By ERROR_BANNER = By.xpath("//div[contains(@class,'auth-error')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Login page (/login)")
    public LoginPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(EMAIL_INPUT)
                && actions.isDisplayed(PASSWORD_INPUT)
                && actions.isDisplayed(SIGN_IN_SUBMIT_BUTTON);
    }

    @Step("Enter email on Login page: {email}")
    public LoginPage enterEmail(String email) {
        actions.type(EMAIL_INPUT, email, "Login email input");
        return this;
    }

    @Step("Enter password on Login page")
    public LoginPage enterPassword(String password) {
        actions.type(PASSWORD_INPUT, password, "Login password input");
        return this;
    }

    @Step("Click password visibility toggle")
    public LoginPage togglePasswordVisibility() {
        actions.click(SHOW_PASSWORD_BUTTON, "Password visibility toggle button");
        return this;
    }

    public String getPasswordInputType() {
        return actions.getAttribute(PASSWORD_INPUT, "type");
    }

    @Step("Submit Login form")
    public void submit() {
        actions.click(SIGN_IN_SUBMIT_BUTTON, "Sign in submit button");
    }

    @Step("Login as {email}")
    public void loginAs(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        submit();
    }

    @Step("Click 'Create an account' link")
    public void goToSignUp() {
        actions.click(CREATE_ACCOUNT_LINK, "Create an account link");
    }

    @Step("Click 'Back to home' link")
    public void backToHome() {
        actions.click(BACK_TO_HOME_LINK, "Back to home link");
    }
}

