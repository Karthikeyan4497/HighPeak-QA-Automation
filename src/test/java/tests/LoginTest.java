package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;
import utils.ConfigReader;
import utils.ScreenshotUtils;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage login = new LoginPage(driver);
        HomePage home = new HomePage(driver);
        home.login();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
        Assert.assertTrue(home.isLogoutButtonVisible());
    }

    @Test
    public void invalidLoginTest() {
        try {
            LoginPage login = new LoginPage(driver);
            HomePage home = new HomePage(driver);
            home.login();
            login.login(
                    ConfigReader.getProperty("username"),
                    ConfigReader.getProperty("invalidPassword"));
            Assert.assertEquals(
                    login.getErrorMessage(),
                    "Password is incorrect");
        } catch (AssertionError e) {
            ScreenshotUtils.takeScreenshot(driver, "invalidLoginTest");
            throw e;
        }
    }

    @Test
    public void logoutTest() {
        LoginPage login = new LoginPage(driver);
        HomePage home = new HomePage(driver);
        home.login();
        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
        home.logout();
        Assert.assertTrue(home.isLoginButtonVisible());
    }
}