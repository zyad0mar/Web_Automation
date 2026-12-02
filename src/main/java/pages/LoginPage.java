package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class LoginPage extends WaitUtils {

    // Login page locators
    private final By usernameLocator = By.id("user-name");
    private final By passwordLocator = By.id("password");
    private final By loginButtonLocator = By.id("login-button");
    private final By errorLocator = By.cssSelector("h3[data-test='error']");


    // Login page methods
    public void enterUsername(String username) {
        WebElement field = waitForElementToBeVisible(usernameLocator);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(username);
    }
    public void enterPassword(String password) {
        WebElement field = waitForElementToBeVisible(passwordLocator);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(password);
    }
    public void clickLogin() {
        waitForElementToBeClickable(loginButtonLocator).click();
    }

    public String actualError() {
        return waitForElementToBeVisible(errorLocator).getText();
    }

    public LoginPage(WebDriver driver) {
        super(driver);
    }
}