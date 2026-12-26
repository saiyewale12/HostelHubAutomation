package com.hostelhub.automation.tests;

import com.hostelhub.automation.base.BaseTest;
import com.hostelhub.automation.config.ConfigReader;
import com.hostelhub.automation.pages.owner.OwnerDashboardPage;
import com.hostelhub.automation.pages.owner.OwnerEnquiriesPage;
import com.hostelhub.automation.pages.owner.OwnerOccupantsPage;
import com.hostelhub.automation.pages.owner.OwnerPropertyPage;
import com.hostelhub.automation.pages.owner.OwnerRoomsPage;
import com.hostelhub.automation.pages.owner.OwnerWardensPage;
import com.hostelhub.automation.utils.TestDataGenerator;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

@Epic("HostelHub Owner Portal")
@Feature("Room Inventory, Enquiries, Occupants, Wardens & Property Profile")
public class OwnerWorkflowPositiveTest extends BaseTest {

    @Test(groups = {"positive", "owner"}, description = "Verify Owner dashboard, rooms page, filters, and Add Room modal")
    @Story("Owner Room Inventory")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyOwnerRoomsPageAndModal() {
        loginAsOwner();
        OwnerDashboardPage dashboard = new OwnerDashboardPage(driver);
        Assert.assertTrue(dashboard.isLoaded(), "Owner dashboard should load");

        dashboard.openRooms();
        OwnerRoomsPage roomsPage = new OwnerRoomsPage(driver);
        Assert.assertTrue(roomsPage.isLoaded(), "Owner Rooms page should load");

        roomsPage.filterByStatus("AVAILABLE").resetFilters();
        roomsPage.openAddRoomModal();
        Assert.assertTrue(roomsPage.isAddRoomModalVisible(), "Add Room / Batch modal should open");
        roomsPage.closeModal();
    }

    @Test(groups = {"positive", "owner"}, description = "Verify Owner Enquiries, Occupants, Wardens, and My Hostel pages load positively")
    @Story("Owner Operational Modules")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyOwnerOperationalModulesLoad() {
        loginAsOwner();

        OwnerEnquiriesPage enquiriesPage = new OwnerEnquiriesPage(driver).open();
        Assert.assertTrue(enquiriesPage.isLoaded(), "Owner Enquiries page should load");

        OwnerOccupantsPage occupantsPage = new OwnerOccupantsPage(driver).open();
        Assert.assertTrue(occupantsPage.isLoaded(), "Owner Occupants page should load");
        occupantsPage.filterByStatus("Active residents only")
                .filterByStatus("All occupancy statuses");

        OwnerWardensPage wardensPage = new OwnerWardensPage(driver).open();
        Assert.assertTrue(wardensPage.isLoaded(), "Owner Wardens page should load");

        OwnerPropertyPage propertyPage = new OwnerPropertyPage(driver).open();
        Assert.assertTrue(propertyPage.isLoaded(), "Owner My Hostel profile page should load");
    }

    @Test(groups = {"positive", "owner", "write"}, description = "Opt-in: Create a draft room as Owner and verify it appears in inventory")
    @Story("Create Draft Room")
    @Severity(SeverityLevel.NORMAL)
    public void verifyOwnerCanCreateDraftRoom() {
        if (!ConfigReader.isWriteTestsEnabled()) {
            throw new SkipException("Write tests disabled. Run with -DenableWriteTests=true to execute data-creating tests.");
        }

        loginAsOwner();
        OwnerRoomsPage roomsPage = new OwnerRoomsPage(driver).open();
        String roomNumber = TestDataGenerator.uniqueRoomNumber("QA");

        roomsPage.createDraftRoom(
                roomNumber,
                2,
                "2P — Double Sharing (2 Beds)",
                6500,
                10000,
                "Automated QA positive draft room verification"
        );

        roomsPage.search(roomNumber);
        Assert.assertTrue(roomsPage.isRoomListed(roomNumber), "Newly created draft room should appear in inventory");
    }
}

