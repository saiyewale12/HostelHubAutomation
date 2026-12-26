package com.hostelhub.automation.tests;

import com.hostelhub.automation.base.BaseTest;
import com.hostelhub.automation.pages.admin.AdminBannersPage;
import com.hostelhub.automation.pages.admin.AdminDashboardPage;
import com.hostelhub.automation.pages.admin.AdminOwnerApplicationsPage;
import com.hostelhub.automation.pages.admin.AdminReviewsPage;
import com.hostelhub.automation.pages.admin.AdminRoomsPage;
import com.hostelhub.automation.pages.admin.AdminUsersPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("HostelHub Super Admin Portal")
@Feature("Admin Modules & Moderation Queues")
public class SuperAdminPortalPositiveTest extends BaseTest {

    @Test(groups = {"positive", "admin"}, description = "Verify Super Admin dashboard and Hostels panel load positively")
    @Story("Admin Dashboard & Hostels")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAdminDashboardAndHostels() {
        loginAsSuperAdmin();
        AdminDashboardPage dashboard = new AdminDashboardPage(driver);
        Assert.assertTrue(dashboard.isLoaded(), "Super Admin dashboard should load");
        Assert.assertTrue(dashboard.areAllPanelLinksVisible(), "All panel shortcut links should be visible");

        dashboard.openHostels();
        Assert.assertTrue(dashboard.isHostelsPageLoaded(), "Admin Hostels table page should load");
    }

    @Test(groups = {"positive", "admin"}, description = "Verify Users, Room Approvals, Owner Requests, Hero Banners, and Platform Reviews load")
    @Story("Admin Moderation Panels")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAllAdminModerationPanelsLoad() {
        loginAsSuperAdmin();

        AdminUsersPage usersPage = new AdminUsersPage(driver).open();
        Assert.assertTrue(usersPage.isLoaded(), "Users directory should load");
        usersPage.search("hostelhub");

        AdminRoomsPage roomsPage = new AdminRoomsPage(driver).open();
        Assert.assertTrue(roomsPage.isLoaded(), "Room Listing Approvals page should load");
        roomsPage.showAllRooms();
        roomsPage.showPendingSubmissions();

        AdminOwnerApplicationsPage ownerAppsPage = new AdminOwnerApplicationsPage(driver).open();
        Assert.assertTrue(ownerAppsPage.isLoaded(), "Owner onboarding requests queue should load");
        ownerAppsPage.selectFilter("All");
        ownerAppsPage.selectFilter("Approved");

        AdminBannersPage bannersPage = new AdminBannersPage(driver).open();
        Assert.assertTrue(bannersPage.isLoaded(), "Hero Banner Management page should load");

        AdminReviewsPage reviewsPage = new AdminReviewsPage(driver).open();
        Assert.assertTrue(reviewsPage.isLoaded(), "Platform Reviews Moderation page should load");
        reviewsPage.selectFilter("APPROVED");
        reviewsPage.selectFilter("ALL");
    }
}

