package base;

import Utils.ConfigReader;
import base.DriverManager;
import Utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {
    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeSuite
    public void beforeSuite() {
        logger.info("=== Test Suite Started ===");
    }

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.getBrowser();
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.getBaseUrl());
        logger.info("Browser initialized: " + browser);
        logger.info("Navigated to: " + ConfigReader.getBaseUrl());
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
        logger.info("Browser closed");
    }

    @AfterSuite
    public void afterSuite() {
        logger.info("=== Test Suite Completed ===");
    }
}