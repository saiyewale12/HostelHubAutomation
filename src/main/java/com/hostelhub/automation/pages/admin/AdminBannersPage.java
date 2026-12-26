package com.hostelhub.automation.pages.admin;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Super Admin Hero Banners page (/superadmin/banners).
 * XPath references: frontend/src/pages/AdminBannersPage.tsx
 */
public class AdminBannersPage extends BasePage {

    public static final String PATH = "/superadmin/banners";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Hero Banner Management']");
    public static final By ADD_NEW_BANNER_BUTTON = By.xpath("//button[@type='button' and contains(normalize-space(.), 'Add New Banner')]");

    public AdminBannersPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Hero Banners page (/superadmin/banners)")
    public AdminBannersPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(ADD_NEW_BANNER_BUTTON);
    }
}
