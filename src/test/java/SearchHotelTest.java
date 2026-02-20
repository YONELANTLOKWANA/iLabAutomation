
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SearchHotelPage;
import pages.SelectHotelPage;

public class SearchHotelTest extends BaseTest {

    private SearchHotelPage searchHotelPage;

    @BeforeMethod
    public void setUpBeforeMethod() {
        // Perform login before each test
        // This reuses the credentials but keeps login testing separate
        LoginPage loginPage = new LoginPage(driver);
        searchHotelPage = loginPage.login("AutotestB", "T5SE55");

        // Verify login was successful
        Assert.assertTrue(driver.getCurrentUrl().contains("SearchHotel"),
                "Pre-condition failed: Could not login to Search Hotel page");

        logger.info(" Pre-condition: Login successful with AutotestB");
    }

    @Test(description = "Verify all records in location column are identical after Sydney search")
    public void testLocationColumnSameForSydney() {
        // Test data
        String searchLocation = "Sydney";

        // Step 1: Search for hotels in Sydney
        logger.info("Searching for hotels in: " + searchLocation);
        SelectHotelPage selectHotelPage = searchHotelPage.searchHotelsByLocation(searchLocation);

        // Step 2: Verify we're on Select Hotel page
       // Assert.assertTrue(driver.getCurrentUrl().contains("SelectHotel"),"Search failed - not on Select Hotel page");

        // Step 3: Get all values from location column
        int recordCount = selectHotelPage.getHotelCount();
        logger.info("Found " + recordCount + " records in the table");

        // Step 4: Verify all location column values are the same
        boolean allLocationsSame = selectHotelPage.areAllLocationsSame();

        // Step 5: Assert with detailed message
        Assert.assertTrue(allLocationsSame,
                " Test FAILED: Location column contains different values!");

        // Step 6: Get the consistent location value for reporting
        String consistentLocation = selectHotelPage.getFirstHotelLocation();
        logger.info(" Test PASSED: All " + recordCount +
                " records in location column show: " + consistentLocation);

        // Optional: Print all records for visual verification
        selectHotelPage.printAllHotelDetails();
    }

    @Test(description = "Verify location column consistency for multiple search locations")
    public void testLocationColumnForMultipleSearches() {
        // Test multiple locations to ensure consistency each time
        String[] locationsToTest = {"Sydney", "Melbourne", "London", "Paris"};

        for (String location : locationsToTest) {
            logger.info("==========================================");
            logger.info("Testing location: " + location);

            // Perform search
            SelectHotelPage selectHotelPage = searchHotelPage.searchHotelsByLocation(location);

            // Verify location column
            boolean allSame = selectHotelPage.areAllLocationsSame();
            int recordCount = selectHotelPage.getHotelCount();
            String actualLocation = selectHotelPage.getFirstHotelLocation();

            // Assertions
            Assert.assertTrue(allSame,
                    "Location column has mixed values for search: " + location);
            Assert.assertEquals(actualLocation, location,
                    "First record location doesn't match search criteria");

            logger.info(" PASSED: All " + recordCount +
                    " records show location: " + actualLocation);

            // Navigate back to search for next location
            if (!location.equals(locationsToTest[locationsToTest.length - 1])) {
                driver.navigate().back();
                searchHotelPage = new SearchHotelPage(driver);
            }
        }
    }

}
