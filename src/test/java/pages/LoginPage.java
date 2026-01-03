package pages;

import org.openqa.selenium.*;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.xpath("//button[text()='Login to QKart']");
    By errorMsg = By.id("notistack-snackbar");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {

        WaitUtils.waitForElementVisible(driver, username).sendKeys(user);
        WaitUtils.waitForElementVisible(driver, password).sendKeys(pass);
        WaitUtils.waitForElementToBeClicked(driver, loginBtn).click();
    }

    public String getErrorMessage() {
        return WaitUtils.waitForElementVisible(driver, errorMsg).getText();
    }
}