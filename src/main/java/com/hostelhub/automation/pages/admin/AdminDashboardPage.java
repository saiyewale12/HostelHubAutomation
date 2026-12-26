package com.hostelhub.automation.pages.admin;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Super Admin Dashboard & Hostels panel (/superadmin, /superadmin/hostels).
 * XPath references: frontend/src/pages/AdminDashboardPage.tsx
 */
public class AdminDashboardPage extends BasePage {

    public static final String PATH = "/superadmin";

    public static final By ADMIN_LABEL = By.xpath("//p[normalize-space()='Administration']");
    public static final By WELCOME_HEADING = By.xpath("//h1[starts-with(normalize-space(.), 'Welcome,')]");
    public static final By REFRESH_DATA_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Refresh data']");
    public static final By PLATFORM_HOSTELS_CARD = By.xpath("//a[@href='/superadmin/hostels' and .//p[normalize-space()='Platform hostels']]");
    public static final By PLATFORM_USERS_CARD = By.xpath("//a[@href='/superadmin/users' and .//p[normalize-space()='Platform users']]");

    // Quick panel links
    public static final By REVIEW_OWNER_REQUESTS_LINK = By.xpath("//a[@href='/superadmin/owner-applications' and normalize-space()='Review owner requests']");
    public static final By MANAGE_USERS_LINK = By.xpath("//a[@href='/superadmin/users' and normalize-space()='Manage users']");
    public static final By VIEW_HOSTELS_LINK = By.xpath("//a[@href='/superadmin/hostels' and normalize-space()='View hostels']");
    public static final By REVIEW_ROOMS_LINK = By.xpath("//a[@href='/superadmin/rooms' and normalize-space()='Review room submissions']");
    public static final By HERO_BANNERS_LINK = By.xpath("//a[@href='/superadmin/banners' and normalize-space()='Hero banners']");
    public static final By PLATFORM_REVIEWS_LINK = By.xpath("//a[@href='/superadmin/reviews' and normalize-space()='Platform reviews']");

    // Hostels section
    public static final By HOSTELS_HEADING = By.xpath("//h1[normalize-space()='Hostels']");
    public static final By HOSTELS_TABLE = By.xpath("//table[.//th[normalize-space()='Contact email']]");

    public AdminDashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(ADMIN_LABEL, 10)
                && actions.isDisplayed(WELCOME_HEADING)
                && actions.isDisplayed(PLATFORM_HOSTELS_CARD);
    }

    public boolean areAllPanelLinksVisible() {
        return actions.isDisplayed(REVIEW_OWNER_REQUESTS_LINK)
                && actions.isDisplayed(MANAGE_USERS_LINK)
                && actions.isDisplayed(VIEW_HOSTELS_LINK)
                && actions.isDisplayed(REVIEW_ROOMS_LINK)
                && actions.isDisplayed(HERO_BANNERS_LINK)
                && actions.isDisplayed(PLATFORM_REVIEWS_LINK);
    }

    @Step("Open Hostels section from Super Admin dashboard")
    public void openHostels() {
        actions.click(VIEW_HOSTELS_LINK, "View hostels link");
        waitUtils.waitForVisible(HOSTELS_HEADING);
    }

    public boolean isHostelsPageLoaded() {
        return actions.isDisplayedWithWait(HOSTELS_HEADING, 10);
    }
}

