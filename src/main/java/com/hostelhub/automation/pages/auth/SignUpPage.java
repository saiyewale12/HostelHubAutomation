package com.hostelhub.automation.pages.auth;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Student & Owner Multi-Step Sign Up page.
 * XPath references: frontend/src/pages/SignUpPage.tsx
 */
public class SignUpPage extends BasePage {

    public static final String PATH = "/signup";

    public static final By PAGE_HEADING = By.xpath("//h1[contains(normalize-space(.), 'HostelHub account') or contains(normalize-space(.), 'Owner Onboarding Registration')]");

    // Account type selector tabs
    public static final By STUDENT_TAB_BUTTON = By.xpath("//button[@type='button' and .//span[normalize-space()='Student / Resident']]");
    public static final By OWNER_TAB_BUTTON = By.xpath("//button[@type='button' and .//span[normalize-space()='Hostel / PG Owner']]");

    // Step 0 (Common Student + Owner Account)
    public static final By NAME_INPUT = By.xpath("//input[@id='name']");
    public static final By EMAIL_INPUT = By.xpath("//input[@id='email']");
    public static final By PHONE_INPUT = By.xpath("//input[@id='phone']");
    public static final By PASSWORD_INPUT = By.xpath("//input[@id='password']");
    public static final By CONFIRM_PASSWORD_INPUT = By.xpath("//input[@id='confirmPassword']");
    public static final By CREATE_STUDENT_BUTTON = By.xpath("//button[@type='submit' and normalize-space()='Create Student Account']");
    public static final By CONTINUE_TO_LEGAL_BUTTON = By.xpath("//button[@type='button' and contains(normalize-space(.), 'Continue to Legal Verification')]");

    // Step 1 (Owner Legal Verification)
    public static final By LEGAL_NAME_INPUT = By.xpath("//input[@id='legalName']");
    public static final By PAN_NUMBER_INPUT = By.xpath("//input[@id='panNumber']");
    public static final By BIZ_REG_INPUT = By.xpath("//input[@id='bizReg']");
    public static final By GSTIN_INPUT = By.xpath("//input[@id='gstin']");
    public static final By LEGAL_DOC_FILE_INPUT = By.xpath("//input[@id='legalDocumentsInput']");
    public static final By CONTINUE_TO_PROPERTY_BUTTON = By.xpath("//button[@type='button' and contains(normalize-space(.), 'Continue to Property Location')]");

    // Step 2 (Owner Property Location)
    public static final By PROPERTY_NAME_INPUT = By.xpath("//input[@id='propertyName']");
    public static final By ADDRESS_LINE_INPUT = By.xpath("//input[@id='addressLine']");
    public static final By LOCALITY_INPUT = By.xpath("//input[@id='locality']");
    public static final By CITY_INPUT = By.xpath("//input[@id='city']");
    public static final By STATE_INPUT = By.xpath("//input[@id='state']");
    public static final By PIN_CODE_INPUT = By.xpath("//input[@id='pinCode']");
    public static final By COMPLETE_OWNER_ONBOARDING_BUTTON = By.xpath("//button[@type='submit' and contains(normalize-space(.), 'Complete Owner Onboarding')]");

    // Banners & footer links
    public static final By BACK_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Back']");
    public static final By SUCCESS_BANNER = By.xpath("//div[contains(@class,'bg-green-50')]");
    public static final By ERROR_BANNER = By.xpath("//div[contains(@class,'bg-red-50')]");
    public static final By SIGN_IN_LINK = By.xpath("//a[@href='/login' and normalize-space()='Sign in']");

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Sign Up page (/signup)")
    public SignUpPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(STUDENT_TAB_BUTTON);
        return this;
    }

    @Step("Open Owner Onboarding Sign Up (/signup?role=owner)")
    public SignUpPage openOwnerOnboarding() {
        openPath(PATH + "?role=owner");
        waitUtils.waitForVisible(OWNER_TAB_BUTTON);
        return this;
    }

    @Step("Select 'Student / Resident' tab")
    public SignUpPage selectStudentTab() {
        actions.click(STUDENT_TAB_BUTTON, "Student / Resident tab");
        return this;
    }

    @Step("Select 'Hostel / PG Owner' tab")
    public SignUpPage selectOwnerTab() {
        actions.click(OWNER_TAB_BUTTON, "Hostel / PG Owner tab");
        return this;
    }

    public String getHeadingText() {
        return actions.getText(PAGE_HEADING, "Sign Up heading");
    }

    @Step("Fill Student registration details")
    public SignUpPage fillBasicDetails(String name, String email, String phone, String password, String confirmPassword) {
        actions.type(NAME_INPUT, name, "Full Name input");
        actions.type(EMAIL_INPUT, email, "Email input");
        actions.type(PHONE_INPUT, phone, "Phone input");
        actions.type(PASSWORD_INPUT, password, "Password input");
        actions.type(CONFIRM_PASSWORD_INPUT, confirmPassword, "Confirm Password input");
        return this;
    }

    @Step("Submit Student account creation")
    public void submitStudentSignUp() {
        actions.click(CREATE_STUDENT_BUTTON, "Create Student Account button");
    }

    @Step("Proceed to Owner Step 2 (Legal Verification)")
    public SignUpPage continueToLegalVerification() {
        actions.click(CONTINUE_TO_LEGAL_BUTTON, "Continue to Legal Verification button");
        waitUtils.waitForVisible(LEGAL_NAME_INPUT);
        return this;
    }

    public boolean isLegalStepVisible() {
        return actions.isDisplayedWithWait(LEGAL_NAME_INPUT, 5)
                && actions.isDisplayed(PAN_NUMBER_INPUT);
    }

    @Step("Fill Owner Step 2 Legal & PAN details")
    public SignUpPage fillLegalVerificationDetails(String legalName, String panNumber, String legalDocAbsolutePath) {
        actions.type(LEGAL_NAME_INPUT, legalName, "Legal Business / Entity Name input");
        actions.type(PAN_NUMBER_INPUT, panNumber, "PAN Number input");
        actions.uploadFile(LEGAL_DOC_FILE_INPUT, legalDocAbsolutePath, "Legal Verification Documents file input");
        return this;
    }

    @Step("Proceed to Owner Step 3 (Property Location)")
    public SignUpPage continueToPropertyLocation() {
        actions.click(CONTINUE_TO_PROPERTY_BUTTON, "Continue to Property Location button");
        waitUtils.waitForVisible(PROPERTY_NAME_INPUT);
        return this;
    }

    @Step("Fill Owner Step 3 Property & Address details")
    public SignUpPage fillPropertyDetails(String propertyName, String addressLine, String locality, String city, String state, String pinCode) {
        actions.type(PROPERTY_NAME_INPUT, propertyName, "Property Name input");
        actions.type(ADDRESS_LINE_INPUT, addressLine, "Street Address input");
        if (locality != null && !locality.isBlank()) {
            actions.type(LOCALITY_INPUT, locality, "Locality input");
        }
        actions.type(CITY_INPUT, city, "City input");
        actions.type(STATE_INPUT, state, "State input");
        actions.type(PIN_CODE_INPUT, pinCode, "PIN Code input");
        return this;
    }

    @Step("Submit complete Owner Onboarding registration")
    public void submitOwnerOnboarding() {
        actions.click(COMPLETE_OWNER_ONBOARDING_BUTTON, "Complete Owner Onboarding button");
    }

    public boolean isSuccessMessageVisible() {
        return actions.isDisplayedWithWait(SUCCESS_BANNER, 15);
    }

    public String getSuccessMessage() {
        return actions.getText(SUCCESS_BANNER, "Sign Up success banner");
    }
}

