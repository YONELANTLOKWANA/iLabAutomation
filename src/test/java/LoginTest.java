
import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchHotelPage;

public class LoginTest extends BaseTest {

    @Test(description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);

        // I can pass credentials from a file on config file
          loginPage.login("AutotestB","T5SE55");


    }
}
