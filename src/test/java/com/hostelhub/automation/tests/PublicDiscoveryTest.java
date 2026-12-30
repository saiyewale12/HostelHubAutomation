package com.hostelhub.automation.tests;

import com.hostelhub.automation.base.BaseTest;
import com.hostelhub.automation.pages.auth.LoginPage;
import com.hostelhub.automation.pages.components.EnquiryModalComponent;
import com.hostelhub.automation.pages.publicpages.AboutPage;
import com.hostelhub.automation.pages.publicpages.AvailableRoomsPage;
import com.hostelhub.automation.pages.publicpages.FeaturesPage;
import com.hostelhub.automation.pages.publicpages.HomePage;
import com.hostelhub.automation.pages.publicpages.HostelDetailsPage;
import com.hostelhub.automation.pages.publicpages.HostelsPage;
import com.hostelhub.automation.pages.publicpages.RoomDetailsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

@Epic("HostelHub Public Discovery")
@Feature("Home, Hostels, Rooms & Navigation")
public class PublicDiscoveryTest extends BaseTest {

    @Test(groups = {"smoke", "positive", "public"}, description = "Verify Home page loads with hero, search bar, and reviews section")
    @Story("Home Page Landing")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Validates that the HostelHub landing page displays the navigation bar, hero heading, search controls, and platform reviews section.")
    public void verifyHomePageLoadsPositively() {
        HomePage homePage = new HomePage(driver).open();

        Assert.assertTrue(navbar().isLoaded(), "Navbar logo should be visible on Home page");
        Assert.assertTrue(homePage.isLoaded(), "Home page core sections should be visible");
        Assert.assertTrue(navbar().isSignInVisible(), "Sign in link should be visible for guests");
        Assert.assertFalse(homePage.getHeroHeadingText().isBlank(), "Hero heading text should not be blank");
        // TEMPORARY: intentional failure to verify failure screenshot capture in Jenkins/Allure
        Assert.assertEquals(homePage.getHeroHeadingText(), "INTENTIONAL_FAILURE_FOR_SCREENSHOT_TEST",
                "Intentional failure to test screenshot capture on failed test case");
    }

    @Test(groups = {"smoke", "positive", "public"}, description = "Verify top navigation links route to all public pages")
    @Story("Global Navigation")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyTopNavbarNavigation() {
        new HomePage(driver).open();

        navbar().goToAbout();
        Assert.assertTrue(new AboutPage(driver).isLoaded(), "About page should load mission, vision, and values cards");

        navbar().goToHostels();
        Assert.assertTrue(new HostelsPage(driver).isLoaded(), "Hostels directory should load");

        navbar().goToRooms();
        Assert.assertTrue(new AvailableRoomsPage(driver).isLoaded(), "Available Rooms directory should load");

        navbar().goToFeatures();
        Assert.assertTrue(new FeaturesPage(driver).isLoaded(), "Features page should load");

        navbar().goHome();
        Assert.assertTrue(new HomePage(driver).isLoaded(), "Home page should reload cleanly");
    }

    @Test(groups = {"positive", "public"}, description = "Verify Home page stay-type filter switches sections positively")
    @Story("Home Page Search & Filtering")
    @Severity(SeverityLevel.NORMAL)
    public void verifyHomeSearchStayTypeFilter() {
        HomePage homePage = new HomePage(driver).open();

        homePage.search("", "All locations", "Rooms");
        Assert.assertTrue(homePage.isRoomsSectionDisplayed(), "Available Rooms section should be visible when filtering by Rooms");

        if (homePage.isClearFiltersVisible()) {
            homePage.clickClearFilters();
        }
        homePage.search("", "All locations", "Hostels");
        Assert.assertTrue(homePage.isHostelsSectionDisplayed(), "Hostels section should be visible when filtering by Hostels");
    }

    @Test(groups = {"positive", "public"}, description = "Verify Hostels directory search and clear filter flow")
    @Story("Hostels Directory")
    @Severity(SeverityLevel.NORMAL)
    public void verifyHostelsDirectorySearchAndClear() {
        HostelsPage hostelsPage = new HostelsPage(driver).open();
        Assert.assertTrue(hostelsPage.isLoaded(), "Hostels directory page should load");
        Assert.assertTrue(hostelsPage.getListingsCountText().contains("listing"), "Listings badge should display count");

        hostelsPage.search("Hostel");
        hostelsPage.clearFilters();
        Assert.assertTrue(hostelsPage.isLoaded(), "Hostels page should remain healthy after clearing search");
    }

    @Test(groups = {"positive", "public"}, description = "Verify Available Rooms filters (sharing, rent, floor, sort) and reset")
    @Story("Available Rooms Filtering")
    @Severity(SeverityLevel.NORMAL)
    public void verifyAvailableRoomsFiltersAndReset() {
        AvailableRoomsPage roomsPage = new AvailableRoomsPage(driver).open();
        Assert.assertTrue(roomsPage.isLoaded(), "Available Rooms page should load");
        Assert.assertTrue(roomsPage.getCountBadgeText().contains("available room"), "Count badge should show available room count");

        roomsPage.filterBySharing("2P Double Sharing")
                .filterByMaxRent("Up to ₹10,000 /mo")
                .filterByFloor("Floor 1")
                .sortBy("Rent: Low to High")
                .resetFilters();

        Assert.assertTrue(roomsPage.isLoaded(), "Available Rooms page should remain loaded after resetting filters");
    }

    @Test(groups = {"positive", "public"}, description = "Verify navigating from Hostels directory to Hostel Details and Room Details")
    @Story("Listing Details")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyHostelAndRoomDetailsFlow() {
        HostelsPage hostelsPage = new HostelsPage(driver).open();
        if (hostelsPage.getHostelCardCount() == 0) {
            throw new SkipException("No published hostels found in environment; skipping details navigation check.");
        }

        hostelsPage.openFirstHostelDetails();
        HostelDetailsPage hostelDetails = new HostelDetailsPage(driver);
        Assert.assertTrue(hostelDetails.isLoaded(), "Hostel details page should load heading and rooms section");

        if (hostelDetails.getRoomCardCount() == 0) {
            throw new SkipException("First hostel has no published available rooms; skipping room details check.");
        }

        hostelDetails.openFirstRoomDetails();
        RoomDetailsPage roomDetails = new RoomDetailsPage(driver);
        Assert.assertTrue(roomDetails.isLoaded(), "Room details page should display key specifications");
    }

    @Test(groups = {"positive", "public"}, description = "Verify guest clicking Enquire Now sees Sign in prompt and navigates to Login")
    @Story("Guest Enquiry Redirect")
    @Severity(SeverityLevel.NORMAL)
    public void verifyGuestEnquireRedirectsToLogin() {
        AvailableRoomsPage roomsPage = new AvailableRoomsPage(driver).open();
        if (roomsPage.getRoomCardCount() == 0) {
            throw new SkipException("No available rooms in environment; skipping guest enquiry prompt test.");
        }

        roomsPage.clickFirstEnquireNow();
        EnquiryModalComponent modal = new EnquiryModalComponent(driver);
        Assert.assertTrue(modal.isSignInPromptVisible(), "Unauthenticated user should see 'Sign in to Enquire' prompt");

        modal.clickSignInToContinue();
        Assert.assertTrue(new LoginPage(driver).isLoaded(), "Clicking 'Sign In to Continue' should navigate to Login page");
    }
}

