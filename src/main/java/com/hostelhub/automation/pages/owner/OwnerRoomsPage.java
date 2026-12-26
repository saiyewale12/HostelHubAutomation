package com.hostelhub.automation.pages.owner;

import com.hostelhub.automation.pages.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Owner & Warden Room Inventory & Allocation page (/owner/rooms, /warden/rooms).
 * XPath references: frontend/src/pages/RoomsPage.tsx
 */
public class OwnerRoomsPage extends BasePage {

    public static final String OWNER_PATH = "/owner/rooms";

    public static final By PAGE_HEADING = By.xpath("//h1[normalize-space()='Room Inventory & Allocation']");
    public static final By ADD_ROOM_BUTTON = By.xpath("//button[@type='button' and contains(normalize-space(.), 'Add Room / Batch')]");
    public static final By SEARCH_INPUT = By.xpath("//input[@aria-label='Search rooms']");
    public static final By STATUS_FILTER_TRIGGER = By.xpath("//button[@aria-haspopup='listbox' and @aria-label='Filter rooms by status']");
    public static final By RESET_BUTTON = By.xpath("//button[@type='button' and normalize-space()='Reset']");

    // Create / Edit Room modal
    public static final By MODAL_HEADING = By.xpath("//h2[normalize-space()='Create Room / Physical Units' or starts-with(normalize-space(.), 'Edit Room')]");
    public static final By MODAL_CLOSE_BUTTON = By.xpath("//button[@aria-label='Close modal']");
    public static final By ROOM_NUMBER_INPUT = By.xpath("//label[contains(normalize-space(.), 'Room Number *')]//input");
    public static final By FLOOR_INPUT = By.xpath("//label[contains(normalize-space(.), 'Floor *')]//input");
    public static final By OCCUPANCY_DROPDOWN = By.xpath("//label[contains(normalize-space(.), 'Occupancy Type *')]/following-sibling::div//button[@aria-haspopup='listbox']");
    public static final By CAPACITY_INPUT = By.xpath("//label[contains(normalize-space(.), 'Capacity (Beds) *')]//input");
    public static final By RENT_INPUT = By.xpath("//label[contains(normalize-space(.), 'Monthly Rent (INR) *')]//input");
    public static final By DEPOSIT_INPUT = By.xpath("//label[contains(normalize-space(.), 'Security Deposit *')]//input");
    public static final By DEPOSIT_BASIS_DROPDOWN = By.xpath("//label[contains(normalize-space(.), 'Deposit Basis *')]/following-sibling::div//button[@aria-haspopup='listbox']");
    public static final By ROOM_TYPE_INPUT = By.xpath("//label[contains(normalize-space(.), 'Room Type / Category Name')]//input");
    public static final By AMENITIES_INPUT = By.xpath("//label[contains(normalize-space(.), 'Amenities (comma-separated)')]//input");
    public static final By DESCRIPTION_TEXTAREA = By.xpath("//label[contains(normalize-space(.), 'Room Description')]//textarea");
    public static final By DRAFT_CHECKBOX = By.xpath("//input[@id='draftCheckbox']");
    public static final By MODAL_CANCEL_BUTTON = By.xpath("//form//button[@type='button' and normalize-space()='Cancel']");
    public static final By MODAL_SUBMIT_BUTTON = By.xpath("//form//button[normalize-space()='Create Room' or normalize-space()='Save Draft' or normalize-space()='Update Room']");

    public OwnerRoomsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Owner Rooms page (/owner/rooms)")
    public OwnerRoomsPage open() {
        openPath(OWNER_PATH);
        waitUtils.waitForVisible(PAGE_HEADING);
        return this;
    }

    public boolean isLoaded() {
        return actions.isDisplayedWithWait(PAGE_HEADING, 10)
                && actions.isDisplayed(ADD_ROOM_BUTTON);
    }

    @Step("Search rooms by number: {roomNumber}")
    public OwnerRoomsPage search(String roomNumber) {
        actions.type(SEARCH_INPUT, roomNumber, "Owner rooms search input");
        return this;
    }

    @Step("Filter rooms by status: {status}")
    public OwnerRoomsPage filterByStatus(String status) {
        actions.selectCustomDropdownOption(STATUS_FILTER_TRIGGER, status, "Room status filter");
        return this;
    }

    @Step("Reset room filters")
    public OwnerRoomsPage resetFilters() {
        actions.click(RESET_BUTTON, "Owner Rooms Reset button");
        return this;
    }

    @Step("Open 'Add Room / Batch' modal")
    public OwnerRoomsPage openAddRoomModal() {
        actions.click(ADD_ROOM_BUTTON, "Add Room / Batch button");
        waitUtils.waitForVisible(MODAL_HEADING);
        return this;
    }

    public boolean isAddRoomModalVisible() {
        return actions.isDisplayedWithWait(MODAL_HEADING, 5);
    }

    @Step("Close Room modal")
    public OwnerRoomsPage closeModal() {
        actions.click(MODAL_CANCEL_BUTTON, "Close Room modal Cancel button");
        return this;
    }

    @Step("Create draft room: {roomNumber}")
    public void createDraftRoom(String roomNumber, int floor, String occupancyOption, int rent, int deposit, String description) {
        openAddRoomModal();
        actions.type(ROOM_NUMBER_INPUT, roomNumber, "Room Number input");
        actions.type(FLOOR_INPUT, String.valueOf(floor), "Floor input");
        actions.selectCustomDropdownOption(OCCUPANCY_DROPDOWN, occupancyOption, "Occupancy Type dropdown");
        actions.type(RENT_INPUT, String.valueOf(rent), "Monthly Rent input");
        actions.type(DEPOSIT_INPUT, String.valueOf(deposit), "Security Deposit input");
        actions.type(DESCRIPTION_TEXTAREA, description, "Room Description textarea");
        if (!waitUtils.waitForPresence(DRAFT_CHECKBOX).isSelected()) {
            actions.click(DRAFT_CHECKBOX, "Save as Draft checkbox");
        }
        actions.click(MODAL_SUBMIT_BUTTON, "Save Draft button");
        waitUtils.waitForInvisible(MODAL_HEADING);
    }

    public boolean isRoomListed(String roomNumber) {
        By roomCell = By.xpath("//*[contains(normalize-space(.), '" + roomNumber + "')]");
        return actions.isDisplayedWithWait(roomCell, 8);
    }
}

