package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class SearchHotelPage extends BasePage {

    // Search form elements
    @FindBy(id = "location")
    private WebElement locationDropdown;

    @FindBy(id = "hotels")
    private WebElement hotelsDropdown;

    @FindBy(id = "room_type")
    private WebElement roomTypeDropdown;

    @FindBy(id = "room_nos")
    private WebElement numberOfRoomsDropdown;

    @FindBy(id = "datepick_in")
    private WebElement checkInDate;

    @FindBy(id = "datepick_out")
    private WebElement checkOutDate;

    @FindBy(id = "adult_room")
    private WebElement adultsPerRoomDropdown;

    @FindBy(id = "Submit")
    private WebElement searchButton;

    public SearchHotelPage(WebDriver driver) {
        super(driver);
        waitUtils.waitForElementToBeVisible(locationDropdown);
        logger.info("Search Hotel Page loaded");
    }

    /**
     * Search hotels by location only (uses defaults for other fields)
     */
    public SelectHotelPage searchHotelsByLocation(String location) {
        logger.info("Searching for hotels in: " + location);

        // Select location
        selectDropdownByVisibleText(locationDropdown, location, "Location");

        // Click search
        clickElement(searchButton, "Search button");
        logger.info("Search executed for location: " + location);

        return new SelectHotelPage(driver);
    }

    /**
     * Search with full criteria
     */
    public SelectHotelPage searchHotels(String location, String hotel,
                                        String roomType, String numOfRooms) {
        logger.info("Performing detailed search");

        selectDropdownByVisibleText(locationDropdown, location, "Location");
        selectDropdownByVisibleText(hotelsDropdown, hotel, "Hotel");
        selectDropdownByVisibleText(roomTypeDropdown, roomType, "Room Type");
        selectDropdownByVisibleText(numberOfRoomsDropdown, numOfRooms, "Number of Rooms");

        clickElement(searchButton, "Search button");

        return new SelectHotelPage(driver);
    }

    /**
     * Helper method to select from dropdown
     */
    private void selectDropdownByVisibleText(WebElement dropdown, String value, String fieldName) {
        waitUtils.waitForElementToBeClickable(dropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(value);
        logger.info("Selected " + fieldName + ": " + value);
    }


}