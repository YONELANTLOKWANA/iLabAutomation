package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class SelectHotelPage extends BasePage {

    // Location column - all td elements in the location column
    // Adjust XPath based on actual table structure after inspection
    @FindBy(xpath = "//table[@class='login']//tr[contains(@class, 'row')]/td[3]")
    private List<WebElement> locationColumnCells;

    // Hotel name column (for reference)
    @FindBy(xpath = "//table[@class='login']//tr[contains(@class, 'row')]/td[4]")
    private List<WebElement> hotelNameCells;

    // All result rows
    @FindBy(xpath = "//table[@class='login']//tr[contains(@class, 'row')]")
    private List<WebElement> hotelRows;

    // Continue button (used as page load indicator)
    @FindBy(id = "continue")
    private WebElement continueButton;

    public SelectHotelPage(WebDriver driver) {
        super(driver);
        // Wait for page to fully load
        waitUtils.waitForElementToBeVisible(continueButton);
        waitForTableToLoad();
        logger.info("Select Hotel Page loaded with " + hotelRows.size() + " records");
    }

    /**
     * Get all values from the location column
     * @return List of location strings from each row
     */
    public List<String> getAllLocationColumnValues() {
        List<String> locations = new ArrayList<>();

        if (locationColumnCells.isEmpty()) {
            logger.warn("No location column cells found on page");
            return locations;
        }

        for (WebElement cell : locationColumnCells) {
            String location = cell.getText().trim();
            if (!location.isEmpty()) {
                locations.add(location);
            }
        }

        logger.info("Retrieved " + locations.size() + " values from location column");
        return locations;
    }

    /**
     * Verify if all values in the location column are the same
     * @return true if all location values are identical, false otherwise
     */
    public boolean areAllLocationsSame() {
        List<String> locations = getAllLocationColumnValues();

        if (locations.isEmpty()) {
            logger.error("No location values found to compare");
            return false;
        }

        // Use first location as reference
        String firstLocation = locations.get(0);
        logger.info("Reference location (first record): " + firstLocation);

        // Compare each subsequent location with the first
        boolean allSame = true;
        for (int i = 1; i < locations.size(); i++) {
            String currentLocation = locations.get(i);
            if (!currentLocation.equals(firstLocation)) {
                logger.error("Mismatch at row " + (i+1) +
                        ": found '" + currentLocation +
                        "', expected '" + firstLocation + "'");
                allSame = false;
            }
        }

        if (allSame) {
            logger.info("All " + locations.size() +
                    " records in location column are identical: " + firstLocation);
        } else {
            logger.error(" Location column contains different values");
        }

        return allSame;
    }

    /**
     * Get the location value from the first record
     * @return Location of first hotel
     */
    public String getFirstHotelLocation() {
        List<String> locations = getAllLocationColumnValues();
        if (!locations.isEmpty()) {
            return locations.get(0);
        }
        return "";
    }

    /**
     * Get number of records in the table
     * @return Count of hotel rows
     */
    public int getHotelCount() {
        return hotelRows.size();
    }

    /**
     * Get all hotel names from the table
     * @return List of hotel names
     */
    public List<String> getAllHotelNames() {
        List<String> names = new ArrayList<>();
        for (WebElement cell : hotelNameCells) {
            names.add(cell.getText().trim());
        }
        return names;
    }

    /**
     * Print all hotel details for debugging and visual verification
     */
    public void printAllHotelDetails() {
        List<String> locations = getAllLocationColumnValues();
        List<String> names = getAllHotelNames();

        if (locations.isEmpty()) {
            System.out.println("No records found in the table");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("SELECT HOTEL PAGE - ALL RECORDS");
        System.out.println("=".repeat(60));

        // Print header
        System.out.printf("%-4s | %-30s | %-15s%n", "Row", "Hotel Name", "Location");
        System.out.println("-".repeat(60));

        // Print each record
        for (int i = 0; i < locations.size(); i++) {
            String hotelName = (i < names.size()) ? names.get(i) : "Unknown";
            String location = locations.get(i);
            System.out.printf("%-4d | %-30s | %-15s%n",
                    (i+1), hotelName, location);
        }

        System.out.println("=".repeat(60));

        // Print summary
        boolean allSame = areAllLocationsSame();
        String status = allSame ? " ALL SAME" : " DIFFERENT VALUES";
        System.out.println("Location Column Status: " + status);
        System.out.println("Total Records: " + locations.size());
    }

    /**
     * Wait for table to be fully populated
     */
    private void waitForTableToLoad() {
        // Wait for at least one location cell to be present and have text
        waitUtils.waitForElementToBeVisible(continueButton);

        // Additional wait for table data
        int maxAttempts = 10;
        int attempts = 0;
        while (locationColumnCells.isEmpty() && attempts < maxAttempts) {
            waitUtils.staticWait(500);
            attempts++;
        }

        if (locationColumnCells.isEmpty()) {
            logger.warn("Table may not have loaded completely after " + maxAttempts + " attempts");
        }
    }
}