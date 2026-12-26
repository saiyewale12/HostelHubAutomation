package com.hostelhub.automation.tests;

import com.hostelhub.automation.base.BaseTest;
import com.hostelhub.automation.base.TestAccountStore;
import com.hostelhub.automation.config.ConfigReader;
import com.hostelhub.automation.pages.auth.SignUpPage;
import com.hostelhub.automation.utils.TestDataGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;

@Epic("HostelHub Registration")
@Feature("Student Sign Up & Owner 3-Step Onboarding Wizard")
public class StudentRegistrationPositiveTest extends BaseTest {

    @Test(groups = {"smoke", "positive", "registration"}, description = "Verify Sign Up toggles positively between Student and Owner tabs")
    @Story("Sign Up Account Type Toggle")
    @Severity(SeverityLevel.NORMAL)
    public void verifySignUpAccountTypeTabsToggle() {
        SignUpPage signUpPage = new SignUpPage(driver).open();
        Assert.assertTrue(signUpPage.getHeadingText().contains("Create your HostelHub account"),
                "Student tab heading should be displayed by default");

        signUpPage.selectOwnerTab();
        Assert.assertTrue(signUpPage.getHeadingText().contains("Owner Onboarding Registration"),
                "Owner tab heading should appear after switching tabs");

        signUpPage.selectStudentTab();
        Assert.assertTrue(signUpPage.getHeadingText().contains("Create your HostelHub account"),
                "Switching back to Student tab should restore student heading");
    }

    @Test(groups = {"smoke", "positive", "registration"}, description = "Create a fresh Student account via Sign Up UI and verify redirect to Login")
    @Story("Student Account Creation")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Registers a brand new Student account via /signup UI and stores it in TestAccountStore for subsequent login & portal tests.")
    public void verifyStudentAccountRegistration() {
        SignUpPage signUpPage = new SignUpPage(driver).open();
        String name = "QA Automation Student";
        String email = TestDataGenerator.uniqueEmail("qa.student");
        String phone = TestDataGenerator.uniqueIndianMobile();
        String password = ConfigReader.getSignupDefaultPassword();

        signUpPage.fillBasicDetails(name, email, phone, password, password)
                .submitStudentSignUp();

        Assert.assertTrue(signUpPage.isSuccessMessageVisible(), "Registration success banner should appear");
        Assert.assertTrue(signUpPage.getSuccessMessage().contains("created successfully"),
                "Success banner should confirm account creation");
        Assert.assertTrue(signUpPage.waitForUrlContains("/login"),
                "Student should be redirected to /login after successful registration");

        TestAccountStore.setStudent(new TestAccountStore.Account(name, email, phone, password, ""));
    }

    @Test(groups = {"positive", "registration"}, description = "Verify Owner 3-step onboarding signup submits successfully with legal PDF upload")
    @Story("Owner Onboarding Full Submission")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Completes all 3 steps of /signup?role=owner (Personal Account, Legal & PAN + PDF upload, Property Location) and verifies redirect to the Owner Verification status dashboard.")
    public void verifyOwnerOnboardingThreeStepSignUp() {
        String name = "QA Onboarding Owner";
        String email = TestDataGenerator.uniqueEmail("qa.pending.owner");
        String phone = TestDataGenerator.uniqueIndianMobile();
        String password = ConfigReader.getSignupDefaultPassword();
        String pan = TestDataGenerator.randomPanNumber();
        String propertyName = TestDataGenerator.uniquePropertyName("QA Heritage");
        Path legalPdf = TestDataGenerator.createSampleLegalPdf();

        SignUpPage signUpPage = new SignUpPage(driver).openOwnerOnboarding();
        signUpPage.fillBasicDetails(name, email, phone, password, password)
                .continueToLegalVerification()
                .fillLegalVerificationDetails(name + " Hospitality", pan, legalPdf.toAbsolutePath().toString())
                .continueToPropertyLocation()
                .fillPropertyDetails(propertyName, "Plot 12, FC Road", "Shivajinagar", "Pune", "Maharashtra", "411005")
                .submitOwnerOnboarding();

        Assert.assertTrue(signUpPage.isSuccessMessageVisible(), "Owner onboarding success banner should appear");
        Assert.assertTrue(signUpPage.waitForUrlContains("/owner"),
                "Pending owner should be redirected to /owner verification status dashboard");
    }
}
