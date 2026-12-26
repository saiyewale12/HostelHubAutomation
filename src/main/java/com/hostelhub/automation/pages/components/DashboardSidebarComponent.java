package com.hostelhub.automation.pages.components;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Role-scoped dashboard sidebar component shared by Student, Owner, Warden, and Super Admin portals.
 * XPath references: frontend/src/layouts/DashboardLayout.tsx
 */
public class DashboardSidebarComponent extends BasePage {

    public static final By SIDEBAR = By.xpath("//aside");
    public static final By NAV_DASHBOARD = By.xpath("//aside//nav//a[normalize-space()='Dashboard']");
    public static final By NAV_ENQUIRIES = By.xpath("//aside//nav//a[normalize-space()='Enquiries' or normalize-space()='My Enquiries']");
    public static final By NAV_MY_ADMISSION = By.xpath("//aside//nav//a[normalize-space()='My Admission']");
    public static final By NAV_MY_HOSTEL = By.xpath("//aside//nav//a[normalize-space()='My Hostel']");
    public static final By NAV_ROOMS = By.xpath("//aside//nav//a[normalize-space()='Rooms']");
    public static final By NAV_ROOM_APPROVALS = By.xpath("//aside//nav//a[normalize-space()='Room approvals']");
    public static final By NAV_OCCUPANTS = By.xpath("//aside//nav//a[normalize-space()='Occupants']");
    public static final By NAV_WARDENS = By.xpath("//aside//nav//a[normalize-space()='Wardens']");
    public static final By NAV_USERS = By.xpath("//aside//nav//a[normalize-space()='Users']");
    public static final By NAV_HOSTELS = By.xpath("//aside//nav//a[normalize-space()='Hostels']");
    public static final By NAV_HERO_BANNERS = By.xpath("//aside//nav//a[normalize-space()='Hero banners']");
    public static final By NAV_OWNER_REQUESTS = By.xpath("//aside//nav//a[normalize-space()='Owner requests']");
    public static final By NAV_PLATFORM_REVIEWS = By.xpath("//aside//nav//a[normalize-space()='Platform reviews']");

    public static final By SIGN_OUT_BUTTON = By.xpath("//aside//button[.//span[normalize-space()='Sign Out']]");
    public static final By PUBLIC_SITE_LINK = By.xpath("//main/header//a[@href='/' and contains(normalize-space(.), 'Public Site')]");
    public static final By NOTIFICATION_BELL = By.xpath("//main/header//button[@aria-label='Notifications']");
    public static final By WELCOME_BANNER_USER = By.xpath("//main/header//strong");

    public DashboardSidebarComponent(WebDriver driver) {
        super(driver);
    }

    public boolean isSidebarVisible() {
        return waitUtils.waitForVisible(SIDEBAR).isDisplayed();
    }

    @Step("Open sidebar menu item: {label}")
    public void openMenuByLabel(String label) {
        By link = By.xpath("//aside//nav//a[normalize-space()='" + label + "']");
        actions.click(link, "Sidebar link: " + label);
    }

    @Step("Sign out from dashboard sidebar")
    public void signOut() {
        actions.click(SIGN_OUT_BUTTON, "Sidebar Sign Out button");
    }

    @Step("Navigate to Public Site from dashboard header")
    public void goToPublicSite() {
        actions.click(PUBLIC_SITE_LINK, "Public Site link");
    }

    public String getHeaderUserName() {
        return actions.getText(WELCOME_BANNER_USER, "Dashboard header username");
    }

    public boolean isNotificationBellVisible() {
        return actions.isDisplayedWithWait(NOTIFICATION_BELL, 5);
    }
}

