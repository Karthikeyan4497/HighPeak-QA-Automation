package pages;

import org.openqa.selenium.*;

import utils.WaitUtils;

public class HomePage {

    WebDriver driver;
    By loginBtn = By.xpath("//button[text()='Login']");
    By logoutBtn = By.xpath("//button[text()='Logout']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void login() {
        WaitUtils.waitForElementToBeClicked(driver, loginBtn).click();
    }

    public boolean isLogoutButtonVisible() {
        return driver.findElement(logoutBtn).isDisplayed();
    }

    public boolean isLoginButtonVisible() {
        return driver.findElement(loginBtn).isDisplayed();
    }

    public void logout() {
        WaitUtils.waitForElementToBeClicked(driver, logoutBtn).click();
    }
}