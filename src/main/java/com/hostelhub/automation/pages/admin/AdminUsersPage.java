package com.hostelhub.automation.pages.admin;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Super Admin Users Management page (/superadmin/users).
 * XPath references: frontend/src/pages/UsersPage.tsx
 */
public class AdminUsersPage extends BasePage {

    public static final String PATH = "/superadmin/users";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Users']");
    public static final By SEARCH_INPUT = By.xpath("//input[@aria-label='Search users']");
    public static final By REFRESH_BUTTON = By.xpath("//button[normalize-space()='Refresh']");
    public static final By USERS_TABLE = By.xpath("//table[.//th[normalize-space()='Email']]");

    public AdminUsersPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Users directory (/superadmin/users)")
    public AdminUsersPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(SEARCH_INPUT);
    }

    @Step("Search users: {query}")
    public AdminUsersPage search(String query) {
        actions.type(SEARCH_INPUT, query, "Users search input");
        return this;
    }
}

