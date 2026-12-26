package com.hostelhub.automation.pages.components;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Room Enquiry Modal component (both unauthenticated sign-in prompt and authenticated submission form).
 * XPath references: frontend/src/components/EnquiryModal.tsx
 */
public class EnquiryModalComponent extends BasePage {

    // Unauthenticated prompt
    public static final By SIGN_IN_PROMPT_HEADING = By.xpath("//h3[normalize-space()='Sign in to Enquire']");
    public static final By SIGN_IN_TO_CONTINUE_BUTTON = By.xpath("//button[contains(normalize-space(.), 'Sign In to Continue')]");
    public static final By PROMPT_CANCEL_BUTTON = By.xpath("//h3[normalize-space()='Sign in to Enquire']/ancestor::div[contains(@class,'rounded-2xl')]//button[normalize-space()='Cancel']");

    // Authenticated modal
    public static final By MODAL_HEADING = By.xpath("//span[normalize-space()='Student Accommodation']/following-sibling::h2");
    public static final By CLOSE_DIALOG_BUTTON = By.xpath("//button[@aria-label='Close dialog']");
    public static final By OCCUPANTS_DROPDOWN = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Number of Occupants']");
    public static final By MOVE_IN_DATE_INPUT = By.xpath("//form//input[@type='date']");
    public static final By MESSAGE_TEXTAREA = By.xpath("//form//textarea");
    public static final By SUBMIT_ENQUIRY_BUTTON = By.xpath("//form//button[@type='submit' and contains(normalize-space(.), 'Submit Enquiry')]");
    public static final By FORM_CANCEL_BUTTON = By.xpath("//form//button[@type='button' and normalize-space()='Cancel']");

    // Success state
    public static final By SUCCESS_HEADING = By.xpath("//h3[normalize-space()='Your Enquiry has been Sent!']");
    public static final By REFERENCE_ID_TEXT = By.xpath("//p[contains(normalize-space(.), 'Reference ID:')]/span");
    public static final By OPEN_MY_ENQUIRIES_BUTTON = By.xpath("//button[contains(normalize-space(.), 'Open in') and contains(normalize-space(.), 'My Enquiries')]");
    public static final By SUCCESS_CLOSE_BUTTON = By.xpath("//h3[normalize-space()='Your Enquiry has been Sent!']/ancestor::div[contains(@class,'rounded-2xl')]//button[normalize-space()='Close']");

    public EnquiryModalComponent(WebDriver driver) {
        super(driver);
    }

    public boolean isSignInPromptVisible() {
        return actions.isDisplayedWithWait(SIGN_IN_PROMPT_HEADING, 5);
    }

    @Step("Click 'Sign In to Continue' on Enquiry prompt")
    public void clickSignInToContinue() {
        actions.click(SIGN_IN_TO_CONTINUE_BUTTON, "Sign In to Continue button");
    }

    @Step("Cancel unauthenticated Enquiry prompt")
    public void cancelSignInPrompt() {
        actions.click(PROMPT_CANCEL_BUTTON, "Cancel Enquiry prompt button");
    }

    public boolean isFormVisible() {
        return actions.isDisplayedWithWait(SUBMIT_ENQUIRY_BUTTON, 5);
    }

    @Step("Fill enquiry form (beds={bedsLabel}, moveIn={moveInDate})")
    public EnquiryModalComponent fillEnquiryForm(String bedsLabel, String moveInDate, String message) {
        if (bedsLabel != null && !bedsLabel.isBlank()) {
            actions.selectCustomDropdownOption(OCCUPANTS_DROPDOWN, bedsLabel, "Number of Occupants dropdown");
        }
        if (moveInDate != null && !moveInDate.isBlank()) {
            actions.type(MOVE_IN_DATE_INPUT, moveInDate, "Preferred Move-in Date input");
        }
        if (message != null && !message.isBlank()) {
            actions.type(MESSAGE_TEXTAREA, message, "Enquiry Message textarea");
        }
        return this;
    }

    @Step("Submit room enquiry")
    public void submitEnquiry() {
        actions.click(SUBMIT_ENQUIRY_BUTTON, "Submit Enquiry button");
    }

    public boolean isSuccessDisplayed() {
        return actions.isDisplayedWithWait(SUCCESS_HEADING, 10);
    }

    public String getReferenceNumber() {
        return actions.getText(REFERENCE_ID_TEXT, "Enquiry Reference ID");
    }

    @Step("Click 'Open in My Enquiries' after submitting enquiry")
    public void openInMyEnquiries() {
        actions.click(OPEN_MY_ENQUIRIES_BUTTON, "Open in My Enquiries button");
    }

    @Step("Close enquiry modal")
    public void closeDialog() {
        actions.click(CLOSE_DIALOG_BUTTON, "Close Enquiry dialog button");
    }
}

