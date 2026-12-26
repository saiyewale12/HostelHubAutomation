package com.hostelhub.automation.tests;

import com.hostelhub.automation.base.BaseTest;
import com.hostelhub.automation.pages.publicpages.AvailableRoomsPage;
import com.hostelhub.automation.pages.publicpages.HomePage;
import com.hostelhub.automation.pages.publicpages.HostelsPage;
import com.hostelhub.automation.pages.student.StudentAdmissionsPage;
import com.hostelhub.automation.pages.student.StudentDashboardPage;
import com.hostelhub.automation.pages.student.StudentEnquiriesPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("HostelHub Student Portal")
@Feature("Student Dashboard, Enquiries, Admissions & Review Modal")
public class StudentJourneyPositiveTest extends BaseTest {

    @Test(groups = {"positive", "student"}, description = "Verify Student dashboard metric cards and quick navigation actions")
    @Story("Student Dashboard")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyStudentDashboardAndQuickActions() {
        loginAsStudent();
        StudentDashboardPage dashboard = new StudentDashboardPage(driver);

        Assert.assertTrue(dashboard.isLoaded(), "Student dashboard should load");
        Assert.assertTrue(dashboard.areMetricCardsVisible(), "All 4 student metric cards should be visible");
        Assert.assertTrue(sidebar().isNotificationBellVisible(), "Notification bell should be visible for authenticated student");

        dashboard.openSearchRooms();
        Assert.assertTrue(new AvailableRoomsPage(driver).isLoaded(), "Search Rooms action should open Available Rooms");

        driver.navigate().back();
        dashboard.openExploreHostels();
        Assert.assertTrue(new HostelsPage(driver).isLoaded(), "Explore Hostels action should open Hostels page");
    }

    @Test(groups = {"positive", "student"}, description = "Verify Student My Enquiries page loads and status filtering works")
    @Story("Student Enquiries")
    @Severity(SeverityLevel.NORMAL)
    public void verifyStudentEnquiriesPageAndFilters() {
        loginAsStudent();
        StudentEnquiriesPage enquiriesPage = new StudentEnquiriesPage(driver).open();

        Assert.assertTrue(enquiriesPage.isLoaded(), "Student Enquiries page should display heading and metric cards");
        enquiriesPage.filterByStatus("Active (In Negotiation)")
                .filterByStatus("All Enquiries")
                .refresh();
        Assert.assertTrue(enquiriesPage.isLoaded(), "Student Enquiries page should remain loaded after filter and refresh");
    }

    @Test(groups = {"positive", "student"}, description = "Verify Student My Admissions page loads cleanly")
    @Story("Student Admissions")
    @Severity(SeverityLevel.NORMAL)
    public void verifyStudentAdmissionsPageLoads() {
        loginAsStudent();
        StudentAdmissionsPage admissionsPage = new StudentAdmissionsPage(driver).open();

        Assert.assertTrue(admissionsPage.isLoaded(), "My Admissions page heading should be visible");
        Assert.assertTrue(admissionsPage.hasActiveAdmissionOrEmptyState(), "Page should render either active admission or empty state");
    }

    @Test(groups = {"positive", "student"}, description = "Verify authenticated student can open and dismiss the Platform Review modal")
    @Story("Platform Reviews UI")
    @Severity(SeverityLevel.MINOR)
    public void verifyStudentCanOpenAndCloseReviewModal() {
        loginAsStudent();
        HomePage homePage = new HomePage(driver).open();

        homePage.openReviewModal();
        Assert.assertTrue(homePage.isReviewModalVisible(), "Review modal should open for authenticated student");
        homePage.closeReviewModal();
    }
}
