package com.hostelhub.automation.pages.components;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Public top navigation bar component.
 * XPath references: frontend/src/components/Navbar.tsx
 */
public class NavbarComponent extends BasePage {

    public static final By BRAND_LOGO = By.xpath("//header//a[@aria-label='HostelHub home']");
    public static final By NAV_HOME = By.xpath("//nav[@aria-label='Main navigation']//a[@href='/' and normalize-space()='Home']");
    public static final By NAV_ABOUT = By.xpath("//nav[@aria-label='Main navigation']//a[@href='/about' and normalize-space()='About']");
    public static final By NAV_HOSTELS = By.xpath("//nav[@aria-label='Main navigation']//a[@href='/hostels' and normalize-space()='Hostels']");
    public static final By NAV_ROOMS = By.xpath("//nav[@aria-label='Main navigation']//a[@href='/rooms' and normalize-space()='Rooms']");
    public static final By NAV_FEATURES = By.xpath("//nav[@aria-label='Main navigation']//a[@href='/features' and normalize-space()='Features']");
    public static final By NAV_MY_ENQUIRIES = By.xpath("//nav[@aria-label='Main navigation']//a[@href='/student/enquiries' and normalize-space()='My Enquiries']");

    public static final By SEARCH_HOSTELS_ICON = By.xpath("//header//a[@aria-label='Search hostels']");
    public static final By NOTIFICATION_BELL = By.xpath("//header//button[@aria-label='Notifications']");
    public static final By SIGN_IN_LINK = By.xpath("//header//a[@href='/login' and normalize-space()='Sign in']");
    public static final By LIST_YOUR_HOSTEL_LINK = By.xpath("//header//a[normalize-space()='List Your Hostel']");
    public static final By OWNER_PORTAL_LINK = By.xpath("//header//a[normalize-space()='Owner Portal']");
    public static final By WARDEN_PORTAL_LINK = By.xpath("//header//a[normalize-space()='Warden Portal']");
    public static final By ADMIN_PORTAL_LINK = By.xpath("//header//a[normalize-space()='Admin Portal']");
    public static final By SIGN_OUT_BUTTON = By.xpath("//header//button[normalize-space()='Sign out']");

    public NavbarComponent(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitUtils.waitForVisible(BRAND_LOGO).isDisplayed();
    }

    @Step("Click 'Home' in navbar")
    public void goHome() {
        actions.click(NAV_HOME, "Navbar Home link");
    }

    @Step("Click 'About' in navbar")
    public void goToAbout() {
        actions.click(NAV_ABOUT, "Navbar About link");
    }

    @Step("Click 'Hostels' in navbar")
    public void goToHostels() {
        actions.click(NAV_HOSTELS, "Navbar Hostels link");
    }

    @Step("Click 'Rooms' in navbar")
    public void goToRooms() {
        actions.click(NAV_ROOMS, "Navbar Rooms link");
    }

    @Step("Click 'Features' in navbar")
    public void goToFeatures() {
        actions.click(NAV_FEATURES, "Navbar Features link");
    }

    @Step("Click 'My Enquiries' in navbar")
    public void goToMyEnquiries() {
        actions.click(NAV_MY_ENQUIRIES, "Navbar My Enquiries link");
    }

    @Step("Click 'Sign in' in navbar")
    public void clickSignIn() {
        actions.click(SIGN_IN_LINK, "Navbar Sign in link");
    }

    @Step("Click 'List Your Hostel' in navbar")
    public void clickListYourHostel() {
        actions.click(LIST_YOUR_HOSTEL_LINK, "Navbar List Your Hostel link");
    }

    @Step("Click 'Sign out' in navbar")
    public void clickSignOut() {
        actions.click(SIGN_OUT_BUTTON, "Navbar Sign out button");
    }

    public boolean isSignOutVisible() {
        return actions.isDisplayedWithWait(SIGN_OUT_BUTTON, 5);
    }

    public boolean isSignInVisible() {
        return actions.isDisplayedWithWait(SIGN_IN_LINK, 5);
    }
}

