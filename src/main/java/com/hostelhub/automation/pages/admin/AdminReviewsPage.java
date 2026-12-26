package com.hostelhub.automation.pages.admin;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Super Admin Platform Reviews Moderation page (/superadmin/reviews).
 * XPath references: frontend/src/pages/AdminReviewsPage.tsx
 */
public class AdminReviewsPage extends BasePage {

    public static final String PATH = "/superadmin/reviews";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Platform Reviews Moderation']");
    public static final By PENDING_FILTER = By.xpath("//button[normalize-space()='PENDING']");
    public static final By APPROVED_FILTER = By.xpath("//button[normalize-space()='APPROVED']");
    public static final By ALL_FILTER = By.xpath("//button[normalize-space()='ALL']");

    public AdminReviewsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Platform Reviews Moderation page (/superadmin/reviews)")
    public AdminReviewsPage open() {
        openPath(PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(PENDING_FILTER)
                && actions.isDisplayed(APPROVED_FILTER)
                && actions.isDisplayed(ALL_FILTER);
    }

    @Step("Filter platform reviews by status: {status}")
    public void selectFilter(String status) {
        By btn = By.xpath("//button[normalize-space()='" + status + "']");
        actions.click(btn, "Review status filter: " + status);
    }
}

