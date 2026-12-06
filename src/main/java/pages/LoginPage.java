package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage extends WaitUtils {

    // Login page locators
    private final By usernameLocator = By.id("user-name");
    private final By passwordLocator = By.id("password");
    private final By loginButtonLocator = By.id("login-button");
    private final By errorLocator = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Login page methods
    public void enterUsername(String username) {
        type(usernameLocator, username);
    }

    public void enterPassword(String password) {
        type(passwordLocator, password);
    }

    public void clickLogin() {
        click(loginButtonLocator);
    }

    public String actualError() {
        return getText(errorLocator);
    }
}
