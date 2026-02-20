package base;

import Utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class BasePage {

        protected WebDriver driver;
        protected WaitUtils waitUtils;
        protected static final Logger logger = LogManager.getLogger(BasePage.class);

        public BasePage(WebDriver driver) {
            this.driver = driver;
            this.waitUtils = new WaitUtils(driver);
            PageFactory.initElements(driver, this);
        }

        // Common page methods
        public void clickElement(WebElement element, String elementName) {
            try {
                waitUtils.waitForElementToBeClickable(element);
                element.click();
                logger.info("Clicked on: " + elementName);
            } catch (Exception e) {
                logger.error("Failed to click on: " + elementName);
                throw e;
            }
        }

        public void enterText(WebElement element, String text, String elementName) {
            try {
                waitUtils.waitForElementToBeVisible(element);
                element.clear();
                element.sendKeys(text);
                logger.info("Entered text '" + text + "' in: " + elementName);
            } catch (Exception e) {
                logger.error("Failed to enter text in: " + elementName);
                throw e;
            }
        }

        public String getElementText(WebElement element, String elementName) {
            try {
                waitUtils.waitForElementToBeVisible(element);
                String text = element.getText();
                logger.info("Got text from: " + elementName + " - Text: " + text);
                return text;
            } catch (Exception e) {
                logger.error("Failed to get text from: " + elementName);
                throw e;
            }
        }

        public boolean isElementDisplayed(WebElement element, String elementName) {
            try {
                boolean isDisplayed = element.isDisplayed();
                logger.info("Element " + elementName + " displayed: " + isDisplayed);
                return isDisplayed;
            } catch (Exception e) {
                logger.error("Element " + elementName + " not displayed");
                return false;
            }
        }

        public void selectDropdownByValue(WebElement element, String value, String elementName) {
            try {
                Select dropdown = new Select(element);
                dropdown.selectByValue(value);
                logger.info("Selected value '" + value + "' from dropdown: " + elementName);
            } catch (Exception e) {
                logger.error("Failed to select value from dropdown: " + elementName);
                throw e;
            }
        }

        public String getPageTitle() {
            return driver.getTitle();
        }
    }

