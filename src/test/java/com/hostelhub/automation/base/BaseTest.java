package com.hostelhub.automation.base;

import com.hostelhub.automation.config.ConfigReader;
import com.hostelhub.automation.driver.DriverManager;
import com.hostelhub.automation.pages.admin.AdminOwnerApplicationsPage;
import com.hostelhub.automation.pages.auth.AdminLoginPage;
import com.hostelhub.automation.pages.auth.LoginPage;
import com.hostelhub.automation.pages.auth.SignUpPage;
import com.hostelhub.automation.pages.components.DashboardSidebarComponent;
import com.hostelhub.automation.pages.components.NavbarComponent;
import com.hostelhub.automation.pages.owner.OwnerWardensPage;
import com.hostelhub.automation.utils.ElementActions;
import com.hostelhub.automation.utils.TestDataGenerator;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.nio.file.Path;

/**
 * Base test class handling WebDriver lifecycle and dynamic account provisioning:
 *   - Student: uses config if provided, otherwise registers via /signup UI.
 *   - Owner:   uses config if provided, otherwise registers via 3-step /signup?role=owner
 *              UI and approves via Super Admin (superadmin@gmail.com).
 *   - Warden:  uses config if provided, otherwise created by the approved Owner via /owner/wardens.
 *   - Super Admin / Admin: uses superadmin@gmail.com / admin@gmail.com + configured password.
 */
public abstract class BaseTest {

    private static final Logger LOG = LoggerFactory.getLogger(BaseTest.class);
    protected WebDriver driver;

    @Parameters({"browser", "headless"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("") String browserParam, @Optional("") String headlessParam) {
        String browser = (browserParam == null || browserParam.isBlank())
                ? ConfigReader.getBrowser()
                : browserParam;
        boolean headless = (headlessParam == null || headlessParam.isBlank())
                ? ConfigReader.isHeadless()
                : Boolean.parseBoolean(headlessParam);

        driver = DriverManager.initDriver(browser, headless);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
        ElementActions.pause(ConfigReader.getBetweenTestsDelayMs());
    }

    protected boolean hasSuperAdminPassword() {
        String pwd = ConfigReader.getSuperAdminPassword();
        return pwd != null && !pwd.isBlank();
    }

    protected boolean hasAdminPassword() {
        String pwd = ConfigReader.getAdminPassword();
        return pwd != null && !pwd.isBlank();
    }

    protected TestAccountStore.Account ensureStudentAccount() {
        String cfgEmail = ConfigReader.getStudentEmail();
        String cfgPwd = ConfigReader.getStudentPassword();
        if (cfgEmail != null && !cfgEmail.isBlank() && cfgPwd != null && !cfgPwd.isBlank()) {
            return new TestAccountStore.Account("Configured Student", cfgEmail, "", cfgPwd, "");
        }

        TestAccountStore.Account existing = TestAccountStore.getStudent();
        if (existing != null) {
            return existing;
        }

        String name = "QA Automation Student";
        String email = TestDataGenerator.uniqueEmail("qa.student");
        String phone = TestDataGenerator.uniqueIndianMobile();
        String password = ConfigReader.getSignupDefaultPassword();

        LOG.info("Creating fresh Student account via Sign Up UI: {}", email);
        SignUpPage signUpPage = new SignUpPage(driver).open();
        signUpPage.fillBasicDetails(name, email, phone, password, password)
                .submitStudentSignUp();
        if (!signUpPage.isSuccessMessageVisible()) {
            throw new IllegalStateException("Student Sign Up did not display success banner for " + email);
        }
        signUpPage.waitForUrlContains("/login");

        TestAccountStore.Account created = new TestAccountStore.Account(name, email, phone, password, "");
        TestAccountStore.setStudent(created);
        return created;
    }

    protected TestAccountStore.Account ensureApprovedOwnerAccount() {
        String cfgEmail = ConfigReader.getOwnerEmail();
        String cfgPwd = ConfigReader.getOwnerPassword();
        if (cfgEmail != null && !cfgEmail.isBlank() && cfgPwd != null && !cfgPwd.isBlank()) {
            return new TestAccountStore.Account("Configured Owner", cfgEmail, "", cfgPwd, "");
        }

        TestAccountStore.Account existing = TestAccountStore.getOwner();
        if (existing != null) {
            return existing;
        }

        if (!hasSuperAdminPassword()) {
            throw new SkipException(
                    "Owner approval requires Super Admin password for " + ConfigReader.getSuperAdminEmail()
                            + ". Pass -DsuperadminPassword=YOUR_PASSWORD (or set superadmin.password in config.properties)."
            );
        }

        String name = "QA Hostel Owner";
        String email = TestDataGenerator.uniqueEmail("qa.owner");
        String phone = TestDataGenerator.uniqueIndianMobile();
        String password = ConfigReader.getSignupDefaultPassword();
        String pan = TestDataGenerator.randomPanNumber();
        String propertyName = TestDataGenerator.uniquePropertyName("QA Sunrise");
        Path legalPdf = TestDataGenerator.createSampleLegalPdf();

        LOG.info("Onboarding fresh Owner via 3-step Sign Up UI: {} ({})", email, propertyName);
        SignUpPage signUpPage = new SignUpPage(driver).openOwnerOnboarding();
        signUpPage.fillBasicDetails(name, email, phone, password, password)
                .continueToLegalVerification()
                .fillLegalVerificationDetails(name + " Hospitality", pan, legalPdf.toAbsolutePath().toString())
                .continueToPropertyLocation()
                .fillPropertyDetails(propertyName, "Plot 42, University Road", "Near Campus Gate", "Pune", "Maharashtra", "411007")
                .submitOwnerOnboarding();

        if (!signUpPage.isSuccessMessageVisible()) {
            throw new IllegalStateException("Owner Onboarding Sign Up did not display success banner for " + email);
        }
        signUpPage.waitForUrlContains("/owner");
        // Sign out pending owner session before logging in as Super Admin
        sidebar().signOut();

        LOG.info("Approving Owner '{}' via Super Admin ({})", propertyName, ConfigReader.getSuperAdminEmail());
        loginAsSuperAdmin();
        AdminOwnerApplicationsPage appsPage = new AdminOwnerApplicationsPage(driver).open();
        appsPage.approveApplicationByPropertyName(propertyName, "Approved automatically by HostelHub positive QA suite.");
        sidebar().signOut();

        TestAccountStore.Account approved = new TestAccountStore.Account(name, email, phone, password, propertyName);
        TestAccountStore.setOwner(approved);
        return approved;
    }

    protected TestAccountStore.Account ensureWardenAccount() {
        String cfgEmail = ConfigReader.getWardenEmail();
        String cfgPwd = ConfigReader.getWardenPassword();
        if (cfgEmail != null && !cfgEmail.isBlank() && cfgPwd != null && !cfgPwd.isBlank()) {
            return new TestAccountStore.Account("Configured Warden", cfgEmail, "", cfgPwd, "");
        }

        TestAccountStore.Account existing = TestAccountStore.getWarden();
        if (existing != null) {
            return existing;
        }

        // Requires an approved Owner session to appoint a Warden
        loginAsOwner();
        String name = "QA Hostel Warden";
        String email = TestDataGenerator.uniqueEmail("qa.warden");
        String phone = TestDataGenerator.uniqueIndianMobile();
        String password = ConfigReader.getSignupDefaultPassword();

        LOG.info("Appointing fresh Warden via /owner/wardens UI: {}", email);
        new OwnerWardensPage(driver).open().appointWarden(name, email, phone, password);
        sidebar().signOut();

        TestAccountStore.Account created = new TestAccountStore.Account(name, email, phone, password, "");
        TestAccountStore.setWarden(created);
        return created;
    }

    protected void loginAsStudent() {
        TestAccountStore.Account student = ensureStudentAccount();
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginAs(student.email(), student.password());
        loginPage.waitForUrlContains("/student");
    }

    protected void loginAsOwner() {
        TestAccountStore.Account owner = ensureApprovedOwnerAccount();
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginAs(owner.email(), owner.password());
        loginPage.waitForUrlContains("/owner");
    }

    protected void loginAsWarden() {
        TestAccountStore.Account warden = ensureWardenAccount();
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginAs(warden.email(), warden.password());
        loginPage.waitForUrlContains("/warden");
    }

    protected void loginAsSuperAdmin() {
        if (!hasSuperAdminPassword()) {
            throw new SkipException(
                    "Super Admin password not configured for " + ConfigReader.getSuperAdminEmail()
                            + ". Pass -DsuperadminPassword=YOUR_PASSWORD (or set superadmin.password in config.properties)."
            );
        }
        AdminLoginPage adminLoginPage = new AdminLoginPage(driver).open();
        adminLoginPage.loginAsSuperAdmin(ConfigReader.getSuperAdminEmail(), ConfigReader.getSuperAdminPassword());
        new DashboardSidebarComponent(driver).isSidebarVisible();
    }

    protected void loginAsAdmin() {
        if (!hasAdminPassword()) {
            throw new SkipException(
                    "Admin password not configured for " + ConfigReader.getAdminEmail()
                            + ". Pass -DadminPassword=YOUR_PASSWORD (or set admin.password in config.properties)."
            );
        }
        AdminLoginPage adminLoginPage = new AdminLoginPage(driver).open();
        adminLoginPage.loginAsSuperAdmin(ConfigReader.getAdminEmail(), ConfigReader.getAdminPassword());
        new DashboardSidebarComponent(driver).isSidebarVisible();
    }

    protected NavbarComponent navbar() {
        return new NavbarComponent(driver);
    }

    protected DashboardSidebarComponent sidebar() {
        return new DashboardSidebarComponent(driver);
    }
}
