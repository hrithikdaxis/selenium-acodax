package Test;

import Base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class SmartProLoginTest extends BaseTest {

    @Test
    public void testValidLogin() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("smartuser", "smartpass");
        Thread.sleep(2000);
        assert driver.getPageSource().contains("Welcome") : "Login failed!";
    }
}
