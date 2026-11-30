package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage extends WaitUtils {

    // Login page locators
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");


    // Login page methods

    // Enter username
    public void enterUsername(String username) {
        waitForElementToBeVisible(usernameField).sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {
        waitForElementToBeVisible(passwordField).sendKeys(password);
    }

    // Click login button
    public void clickLogin() {
        waitForElementToBeClickable(loginButton).click();
    }

    public LoginPage(WebDriver driver) {
        super(driver);
    }
}
