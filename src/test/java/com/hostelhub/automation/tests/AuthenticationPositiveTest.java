package com.hostelhub.automation.tests;

import com.hostelhub.automation.base.BaseTest;
import com.hostelhub.automation.pages.admin.AdminDashboardPage;
import com.hostelhub.automation.pages.auth.AdminLoginPage;
import com.hostelhub.automation.pages.auth.LoginPage;
import com.hostelhub.automation.pages.auth.SignUpPage;
import com.hostelhub.automation.pages.owner.OwnerDashboardPage;
import com.hostelhub.automation.pages.student.StudentDashboardPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("HostelHub Authentication")
@Feature("Positive Login, Password Toggle & Logout Across Roles")
public class AuthenticationPositiveTest extends BaseTest {

    @Test(groups = {"smoke", "positive", "auth"}, description = "Verify Login page elements, password toggle, and navigation to Sign Up")
    @Story("Login UI Controls")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyLoginPageControlsAndPasswordToggle() {
        LoginPage loginPage = new LoginPage(driver).open();
        Assert.assertTrue(loginPage.isLoaded(), "Login page should display email, password, and Sign in button");

        Assert.assertEquals(loginPage.getPasswordInputType(), "password", "Password field should initially be masked");
        loginPage.enterPassword("SamplePass!1").togglePasswordVisibility();
        Assert.assertEquals(loginPage.getPasswordInputType(), "text", "Password field should become visible after toggle");
        loginPage.togglePasswordVisibility();
        Assert.assertEquals(loginPage.getPasswordInputType(), "password", "Password field should mask again on second toggle");

        loginPage.goToSignUp();
        Assert.assertTrue(new SignUpPage(driver).getHeadingText().contains("HostelHub"), "Create an account link should open Sign Up page");
    }

    @Test(groups = {"smoke", "positive", "auth", "student"}, description = "Verify Student login (signed up via UI) and sign out")
    @Story("Student Authentication")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Uses the Student account created via the Sign Up UI procedure (never relies on seeded users), logs in, verifies the Student dashboard, and signs out.")
    public void verifyStudentLoginAndLogout() {
        loginAsStudent();
        StudentDashboardPage dashboard = new StudentDashboardPage(driver);
        Assert.assertTrue(dashboard.isLoaded(), "Student dashboard should load after login");
        Assert.assertTrue(sidebar().isSidebarVisible(), "Dashboard sidebar should be visible");

        sidebar().signOut();
        Assert.assertTrue(new LoginPage(driver).isLoaded(), "Signing out should redirect Student to Login page");
    }

    @Test(groups = {"positive", "auth", "owner"}, description = "Verify Owner login (onboarded via UI + approved by Super Admin) and sign out")
    @Story("Owner Authentication")
    @Severity(SeverityLevel.BLOCKER)
    public void verifyOwnerLoginAndLogout() {
        loginAsOwner();
        OwnerDashboardPage dashboard = new OwnerDashboardPage(driver);
        Assert.assertTrue(dashboard.isLoaded(), "Owner dashboard should load after login");
        Assert.assertTrue(dashboard.getWorkspaceLabel().contains("Owner"), "Workspace label should reflect Owner role");

        sidebar().signOut();
        Assert.assertTrue(new LoginPage(driver).isLoaded(), "Signing out should redirect Owner to Login page");
    }

    @Test(groups = {"positive", "auth", "warden"}, description = "Verify Warden login (appointed by Owner via UI) and sign out")
    @Story("Warden Authentication")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyWardenLoginAndLogout() {
        loginAsWarden();
        OwnerDashboardPage dashboard = new OwnerDashboardPage(driver);
        Assert.assertTrue(dashboard.isLoaded(), "Warden dashboard should load after login");
        Assert.assertTrue(dashboard.getWorkspaceLabel().contains("Warden"), "Workspace label should reflect Warden role");

        sidebar().signOut();
        Assert.assertTrue(new LoginPage(driver).isLoaded(), "Signing out should redirect Warden to Login page");
    }

    @Test(groups = {"smoke", "positive", "auth", "admin"}, description = "Verify Super Admin login (superadmin@gmail.com) and sign out")
    @Story("Super Admin Authentication")
    @Severity(SeverityLevel.BLOCKER)
    public void verifySuperAdminLoginAndLogout() {
        loginAsSuperAdmin();
        AdminDashboardPage adminDashboard = new AdminDashboardPage(driver);
        Assert.assertTrue(adminDashboard.isLoaded(), "Super Admin dashboard should load after login");
        Assert.assertTrue(adminDashboard.areAllPanelLinksVisible(), "All admin panel links should be visible");

        sidebar().signOut();
        Assert.assertTrue(new AdminLoginPage(driver).isLoaded(), "Signing out should return Super Admin to admin login");
    }

    @Test(groups = {"positive", "auth", "admin"}, description = "Verify Admin login (admin@gmail.com) via admin portal and sign out")
    @Story("Admin Authentication")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAdminLoginAndLogout() {
        loginAsAdmin();
        AdminDashboardPage adminDashboard = new AdminDashboardPage(driver);
        Assert.assertTrue(adminDashboard.isLoaded(), "Admin dashboard should load after login");

        sidebar().signOut();
        Assert.assertTrue(new AdminLoginPage(driver).isLoaded(), "Signing out should return Admin to admin login");
    }
}
