package pages;

import base.BasePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login")
    private WebElement loginButton;

    @FindBy(id = "username_show")
    private WebElement username_show;
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        enterText(usernameInput, username, "Username Field");
    }

    public void enterPassword(String password) {
        enterText(passwordInput, password, "Password Field");
    }

    public void clickLoginButton() {
        clickElement(loginButton, "Login Button");

    }

    /**
     * Complete login action and return SearchHotelPage
     */
    public SearchHotelPage login(String username, String password) {
        enterText(usernameInput, username, "Username Field");
        enterText(passwordInput, password, "Password Field");
        clickElement(loginButton, "Login Button");
        return new SearchHotelPage(driver);
    }
    public boolean isLoginUsernameDisplayed() {
        return isElementDisplayed(username_show, "Username displayed");
    }

}